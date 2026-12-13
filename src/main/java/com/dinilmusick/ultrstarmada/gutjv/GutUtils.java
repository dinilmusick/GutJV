package com.dinilmusick.ultrstarmada.gutjv;

import java.util.Locale;

public final class GutUtils {
    public static final String VERSION = "0.1.0";

    private GutUtils() {}

    public static void invariant(boolean condition, String message) {
        if (!condition) {
            throw new IllegalArgumentException(message != null ? message : "GutJV invariant failed");
        }
    }

    public static String normalizeSlug(String value) {
        if (value == null) {
            return "";
        }
        return value.trim()
                .toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-+|-+$", "");
    }
}
