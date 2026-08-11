package com.example.framework.util;

public final class TextUtils {

    private TextUtils() {
    }

    public static String clean(String value) {
        return value == null ? "" : value.trim();
    }
}
