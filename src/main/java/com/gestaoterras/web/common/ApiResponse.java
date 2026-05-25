package com.gestaoterras.web.common;

import java.time.Instant;

public record ApiResponse<T>(Instant timestamp, T data) {

    public ApiResponse(T data) {
        this(Instant.now(), data);
    }
}

