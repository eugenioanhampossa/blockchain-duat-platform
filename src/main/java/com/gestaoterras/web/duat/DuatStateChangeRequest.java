package com.gestaoterras.web.duat;

import jakarta.validation.constraints.Size;

public record DuatStateChangeRequest(@Size(max = 1000) String details) {
}

