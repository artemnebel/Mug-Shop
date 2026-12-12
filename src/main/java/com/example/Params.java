package com.example;

import jakarta.servlet.http.HttpServletRequest;

/** Small helpers for reading request parameters safely. */
final class Params {
    private Params() {
    }

    /** Trimmed parameter value, or "" when missing. */
    static String text(HttpServletRequest req, String name) {
        String v = req.getParameter(name);
        return v == null ? "" : v.trim();
    }

    /** Parses a whole number between min and max, or returns null. */
    static Integer intBetween(String raw, int min, int max) {
        if (raw == null || !raw.trim().matches("\\d{1,9}")) {
            return null;
        }
        int v = Integer.parseInt(raw.trim());
        return v >= min && v <= max ? v : null;
    }

    /** Parses a positive whole number (an ID), or returns null. */
    static Integer positiveInt(String raw) {
        return intBetween(raw, 1, Integer.MAX_VALUE);
    }
}
