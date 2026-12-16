package com.dinilmusick.ultrstarmada.gutjv;

import java.util.*;
import java.util.regex.Pattern;

public final class GutStrings {
    private static final Pattern EMAIL_RE = Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
    private GutStrings() {}

    public static boolean isBlank(String s) { return s == null || s.trim().isEmpty(); }
    public static boolean isNonBlank(String s) { return !isBlank(s); }
    public static boolean isEmail(String s) { return s != null && EMAIL_RE.matcher(s.trim()).matches(); }
    public static boolean startsWithAny(String s, List<String> prefixes) { return prefixes.stream().anyMatch(s::startsWith); }
    public static boolean endsWithAny(String s, List<String> suffixes) { return suffixes.stream().anyMatch(s::endsWith); }
    public static String capitalize(String s) { return (s == null || s.isEmpty()) ? "" : Character.toUpperCase(s.charAt(0)) + s.substring(1); }

    private static List<String> words(String s) {
        String spaced = s.replaceAll("([a-z0-9])([A-Z])", "$1 $2");
        List<String> out = new ArrayList<>();
        for (String p : spaced.split("[^a-zA-Z0-9]+")) { if (!p.isEmpty()) out.add(p); }
        return out;
    }

    public static String camelCase(String s) {
        List<String> ws = words(s);
        if (ws.isEmpty()) return "";
        StringBuilder sb = new StringBuilder(ws.get(0).toLowerCase(Locale.ROOT));
        for (int i = 1; i < ws.size(); i++) sb.append(capitalize(ws.get(i).toLowerCase(Locale.ROOT)));
        return sb.toString();
    }

    public static String kebabCase(String s) { return String.join("-", words(s).stream().map(w -> w.toLowerCase(Locale.ROOT)).toList()); }
    public static String snakeCase(String s) { return String.join("_", words(s).stream().map(w -> w.toLowerCase(Locale.ROOT)).toList()); }
    public static String slugify(String s) { return kebabCase(s); }

    public static String truncate(String s, int maxLen, String suffix) {
        if (maxLen < 0) throw new IllegalArgumentException("maxLen must be >= 0");
        if (s.length() <= maxLen) return s;
        if (maxLen <= suffix.length()) return suffix.substring(0, maxLen);
        return s.substring(0, maxLen - suffix.length()) + suffix;
    }
}
