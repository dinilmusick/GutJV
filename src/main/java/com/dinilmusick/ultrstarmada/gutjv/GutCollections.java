package com.dinilmusick.ultrstarmada.gutjv;
import java.util.*;
public final class GutCollections {
    private GutCollections() {}
    public static <T> List<T> compact(List<T> items) {
        List<T> out = new ArrayList<>();
        for (T item : items) {
            if (item == null || Boolean.FALSE.equals(item)) continue;
            if (item instanceof String s && s.isEmpty()) continue;
            out.add(item);
        }
        return out;
    }
    public static <T> List<T> unique(List<T> items) { return new ArrayList<>(new LinkedHashSet<>(items)); }
    public static <T> List<List<T>> chunk(List<T> items, int size) {
        if (size <= 0) throw new IllegalArgumentException("size must be > 0");
        List<List<T>> out = new ArrayList<>();
        for (int i = 0; i < items.size(); i += size) out.add(items.subList(i, Math.min(items.size(), i + size)));
        return out;
    }
    public static <T> T last(List<T> items) { return items.isEmpty() ? null : items.get(items.size() - 1); }
    public static <K, V> Map<K, V> pick(Map<K, V> map, Collection<K> keys) {
        Map<K, V> out = new LinkedHashMap<>();
        for (K k : keys) if (map.containsKey(k)) out.put(k, map.get(k));
        return out;
    }
    public static <K, V> Map<K, V> omit(Map<K, V> map, Collection<K> keys) {
        Set<K> ks = new HashSet<>(keys);
        Map<K, V> out = new LinkedHashMap<>();
        for (var e : map.entrySet()) if (!ks.contains(e.getKey())) out.put(e.getKey(), e.getValue());
        return out;
    }
    public static double clamp(double v, double min, double max) {
        if (min > max) throw new IllegalArgumentException("min > max");
        return Math.max(min, Math.min(max, v));
    }
    public static boolean inRange(double v, double min, double max) { return v >= min && v <= max; }
    public static double roundTo(double v, int d) { double s = Math.pow(10, d); return Math.round(v * s) / s; }
    public static double sum(Collection<? extends Number> nums) { double t = 0; for (Number n : nums) t += n.doubleValue(); return t; }
}
