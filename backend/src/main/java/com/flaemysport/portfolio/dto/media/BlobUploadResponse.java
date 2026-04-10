package com.flaemysport.portfolio.dto.media;

public record BlobUploadResponse(
        String url,
        String pathname,
        String contentType,
        long sizeBytes
) {
}
