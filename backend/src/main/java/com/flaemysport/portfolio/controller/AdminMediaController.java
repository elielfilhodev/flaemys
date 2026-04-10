package com.flaemysport.portfolio.controller;

import com.flaemysport.portfolio.dto.media.BlobUploadResponse;
import com.flaemysport.portfolio.service.VercelBlobService;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/admin/media")
@PreAuthorize("hasRole('ADMIN')")
public class AdminMediaController {

    private final VercelBlobService vercelBlobService;

    public AdminMediaController(VercelBlobService vercelBlobService) {
        this.vercelBlobService = vercelBlobService;
    }

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public BlobUploadResponse upload(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "folder", defaultValue = "portfolio") String folder
    ) throws Exception {
        byte[] bytes = file.getBytes();
        String contentType = file.getContentType() != null ? file.getContentType() : "application/octet-stream";
        String original = file.getOriginalFilename() != null ? file.getOriginalFilename() : "upload.bin";
        return vercelBlobService.upload(folder, bytes, contentType, original);
    }
}
