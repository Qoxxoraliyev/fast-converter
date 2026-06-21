package com.fastconverter.upload_service.dto;

import java.util.UUID;

public record UploadResponse(
        UUID fileId,
        String fileName,
        String storagePath
) {
}
