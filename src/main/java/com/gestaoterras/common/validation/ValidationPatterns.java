package com.gestaoterras.common.validation;

import java.util.regex.Pattern;

public final class ValidationPatterns {

    static final Pattern MOZAMBICAN_NUIT = Pattern.compile("^\\d{9}$");
    static final Pattern MOZAMBICAN_IDENTITY_CARD = Pattern.compile("^\\d{12}[A-Za-z]$");

    private ValidationPatterns() {
    }
}
