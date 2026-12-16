package com.dinilmusick.ultrstarmada.gutjv;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
public final class GutContracts {
    private GutContracts() {}
    public static class GutError extends RuntimeException {
        public final String code;
        public GutError(String code, String message) { super("[" + code + "] " + message); this.code = code; }
    }
    public record Semver(int major, int minor, int patch) implements Comparable<Semver> {
        public static Semver parse(String raw) {
            String[] p = raw.replaceFirst("^v", "").split("-")[0].split("\\.");
            if (p.length != 3) throw new IllegalArgumentException("invalid semver");
            return new Semver(Integer.parseInt(p[0]), Integer.parseInt(p[1]), Integer.parseInt(p[2]));
        }
        @Override public int compareTo(Semver o) { return Comparator.comparingInt(Semver::major).thenComparingInt(Semver::minor).thenComparingInt(Semver::patch).compare(this, o); }
        @Override public String toString() { return major + "." + minor + "." + patch; }
    }
    public record BackoffPolicy(int baseMs, int maxMs, double multiplier) {
        public int delayForAttempt(int attempt) {
            if (attempt < 0) throw new IllegalArgumentException("attempt < 0");
            return (int) Math.min(maxMs, Math.round(baseMs * Math.pow(multiplier, attempt)));
        }
    }
    public static String generateId(String prefix) { return prefix + "_" + UUID.randomUUID().toString().replace("-", "").substring(0, 16); }
    public static class SemanticInputCache {
        private final Map<String, Object> store = new ConcurrentHashMap<>();
        @SuppressWarnings("unchecked")
        public <T> T resolve(String ns, String payload, Supplier<T> supplier) {
            return (T) store.computeIfAbsent(ns + ":" + payload.hashCode(), k -> supplier.get());
        }
    }
    public static class MemoryStorage {
        private final Map<String, byte[]> objects = new ConcurrentHashMap<>();
        public String put(String key, byte[] data) { String n = GutUrls.normalizeStoragePath(key); objects.put(n, data); return n; }
        public byte[] get(String key) { return objects.get(GutUrls.normalizeStoragePath(key)); }
        public boolean delete(String key) { return objects.remove(GutUrls.normalizeStoragePath(key)) != null; }
    }
}
