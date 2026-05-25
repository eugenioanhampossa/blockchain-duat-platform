package com.gestaoterras.application.document;

public record DownloadedDocument(String originalFilename, String contentType, byte[] bytes) {
}

