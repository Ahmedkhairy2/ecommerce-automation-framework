package com.ecommerce.enums;

import java.util.Arrays;

public enum BrowserType {
    CHROME, EDGE, FIREFOX;

    public static BrowserType fromString(String value) {
        return Arrays.stream(values())
                .filter(b -> b.name().equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Unsupported browser: " + value +
                        ". Supported: " + Arrays.toString(values())));
    }
}
