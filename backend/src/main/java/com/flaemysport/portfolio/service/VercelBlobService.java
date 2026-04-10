package com.flaemysport.portfolio.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.flaemysport.portfolio.dto.media.BlobUploadResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.UUID;

/**
 * Upload via API oficial do Vercel Blob ({@code https://vercel.com/api/blob}), alinhada ao SDK {@code @vercel/blob}.
 */
@Service
public class VercelBlobService {

    private static final Logger log = LoggerFactory.getLogger(VercelBlobService.class);
    private static final String BLOB_API = "https://vercel.com/api/blob";
    private static final String API_VERSION = "12";

    private final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(30))
            .build();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${app.blob.read-write-token:}")
    private String blobToken;

    @Value("${app.blob.add-random-suffix:true}")
    private boolean addRandomSuffix;

    public BlobUploadResponse upload(String folderPrefix, byte[] body, String contentType, String originalFilename) {
        if (blobToken == null || blobToken.isBlank()) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "BLOB_READ_WRITE_TOKEN não configurado no backend");
        }
        String safeName = originalFilename == null ? "file" : originalFilename.replaceAll("[^a-zA-Z0-9._-]", "_");
        String pathname = (folderPrefix == null || folderPrefix.isBlank() ? "uploads" : folderPrefix.replaceAll("^/|/$", ""))
                + "/" + UUID.randomUUID() + "-" + safeName;

        String query = "pathname=" + URLEncoder.encode(pathname, StandardCharsets.UTF_8);
        URI uri = URI.create(BLOB_API + "/?" + query);

        String requestId = UUID.randomUUID().toString();
        HttpRequest.Builder rb = HttpRequest.newBuilder(uri)
                .timeout(Duration.ofMinutes(2))
                .header("Authorization", "Bearer " + blobToken)
                .header("x-api-version", API_VERSION)
                .header("x-vercel-blob-access", "public")
                .header("x-content-type", contentType != null ? contentType : "application/octet-stream")
                .header("x-add-random-suffix", addRandomSuffix ? "1" : "0")
                .header("x-content-length", String.valueOf(body.length))
                .header("x-api-blob-request-id", requestId)
                .header("x-api-blob-request-attempt", "0")
                .PUT(HttpRequest.BodyPublishers.ofByteArray(body));

        try {
            HttpResponse<String> res = httpClient.send(rb.build(), HttpResponse.BodyHandlers.ofString());
            if (res.statusCode() >= 400) {
                log.warn("Blob upload falhou: status={} body={}", res.statusCode(), res.body());
                throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Falha ao enviar arquivo ao Vercel Blob");
            }
            JsonNode root = objectMapper.readTree(res.body());
            String url = root.path("url").asText(null);
            String path = root.path("pathname").asText(pathname);
            if (url == null || url.isBlank()) {
                throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Resposta inválida do Vercel Blob");
            }
            return new BlobUploadResponse(url, path, contentType, body.length);
        } catch (ResponseStatusException e) {
            throw e;
        } catch (Exception e) {
            log.error("Erro ao chamar Vercel Blob", e);
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Erro ao comunicar com Vercel Blob");
        }
    }
}
