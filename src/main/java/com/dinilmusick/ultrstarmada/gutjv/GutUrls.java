package com.dinilmusick.ultrstarmada.gutjv;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
public final class GutUrls {
    private GutUrls() {}
    public static String normalizeStoragePath(String raw) {
        if (raw == null || raw.trim().isEmpty()) throw new IllegalArgumentException("empty storage path");
        String cleaned = raw.replace('\\', '/').trim();
        Deque<String> parts = new ArrayDeque<>();
        for (String seg : cleaned.split("/")) {
            if (seg.isEmpty() || seg.equals(".")) continue;
            if (seg.equals("..")) {
                if (parts.isEmpty()) throw new IllegalArgumentException("unsafe storage path: " + raw);
                parts.removeLast();
            } else parts.addLast(seg);
        }
        if (parts.isEmpty()) throw new IllegalArgumentException("unsafe storage path: " + raw);
        return String.join("/", parts);
    }
    public static String encodeSafePathSegments(String raw) {
        String[] segs = normalizeStoragePath(raw).split("/");
        for (int i = 0; i < segs.length; i++) segs[i] = URLEncoder.encode(segs[i], StandardCharsets.UTF_8).replace("+", "%20");
        return String.join("/", segs);
    }
    public static boolean isUrl(String value) {
        try { URI u = URI.create(value); return ("http".equalsIgnoreCase(u.getScheme()) || "https".equalsIgnoreCase(u.getScheme())) && u.getHost() != null; }
        catch (Exception e) { return false; }
    }
    public static String joinUrl(String base, String... parts) {
        StringBuilder sb = new StringBuilder(base.replaceAll("/+$", ""));
        for (String p : parts) { String t = p.replaceAll("^/+|/+$", ""); if (!t.isEmpty()) sb.append('/').append(t); }
        return sb.toString();
    }
    public static String resolveTrustedApiUrl(String baseUrl, String path, Set<String> allowedHosts) {
        if (!isUrl(baseUrl)) throw new IllegalArgumentException("invalid baseUrl");
        URI u = URI.create(baseUrl);
        if (allowedHosts != null && !allowedHosts.contains(u.getHost())) throw new IllegalArgumentException("untrusted host: " + u.getHost());
        return joinUrl(baseUrl, path);
    }
}
