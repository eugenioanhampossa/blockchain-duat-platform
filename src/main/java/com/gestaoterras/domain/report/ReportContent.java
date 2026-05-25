package com.gestaoterras.domain.report;

public record ReportContent(String fileName, String contentType, byte[] bytes) {
}

