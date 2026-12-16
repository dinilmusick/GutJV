package com.dinilmusick.ultrstarmada.gutjv;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class GutJVTest {
    @Test
    void testAll() {
        assertTrue(GutStrings.isBlank("  "));
        assertTrue(GutStrings.isEmail("dev@skipo.io"));
        assertEquals("helloWorldTest", GutStrings.camelCase("hello_world-test"));
        assertEquals("hello-world", GutStrings.kebabCase("helloWorld"));
        assertEquals("hello_world", GutStrings.snakeCase("helloWorld"));
        assertEquals("ab...", GutStrings.truncate("abcdef", 5, "..."));
        assertEquals(List.of(1, 2), GutCollections.unique(List.of(1, 1, 2)));
        assertEquals(2, GutCollections.chunk(List.of(1, 2, 3), 2).size());
        assertEquals(10.0, GutCollections.clamp(15, 0, 10));
        assertEquals("a/c.txt", GutUrls.normalizeStoragePath("/a/b/../c.txt"));
        assertEquals("https://api.skipo.io/v1/ping", GutUrls.resolveTrustedApiUrl("https://api.skipo.io", "/v1/ping", Set.of("api.skipo.io")));
        assertThrows(IllegalArgumentException.class, () -> GutUrls.resolveTrustedApiUrl("https://evil.com", "/x", Set.of("api.skipo.io")));
        assertTrue(GutContracts.Semver.parse("1.2.3").compareTo(GutContracts.Semver.parse("v1.3.0")) < 0);
        assertEquals(400, new GutContracts.BackoffPolicy(100, 10000, 2.0).delayForAttempt(2));
        assertTrue(GutContracts.generateId("usr").startsWith("usr_"));
        var st = new GutContracts.MemoryStorage();
        st.put("/docs/hi.txt", new byte[]{1, 2});
        assertArrayEquals(new byte[]{1, 2}, st.get("docs/hi.txt"));
        assertTrue(st.delete("docs/hi.txt"));
    }
}
