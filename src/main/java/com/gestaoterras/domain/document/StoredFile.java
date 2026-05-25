package com.gestaoterras.domain.document;

public record StoredFile(String storedFilename, String storagePath, byte[] bytes) {
}

