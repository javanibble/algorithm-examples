package com.javanibble.string;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("KMP")
class KMPTest {

    @Test
    @DisplayName("finds no match in a null haystack")
    void nullHaystack() {
        assertTrue(KMP.kmpMatcher(null, "abc").isEmpty());
    }

    @Test
    @DisplayName("finds no match for a null needle")
    void nullNeedle() {
        assertTrue(KMP.kmpMatcher("abc", null).isEmpty());
    }

    @Test
    @DisplayName("finds no match for an empty needle")
    void emptyNeedle() {
        assertTrue(KMP.kmpMatcher("abc", "").isEmpty());
    }

    @Test
    @DisplayName("finds no match in an empty haystack")
    void emptyHaystack() {
        assertTrue(KMP.kmpMatcher("", "abc").isEmpty());
    }

    @Test
    @DisplayName("finds no match when the needle is not present")
    void noMatch() {
        assertTrue(KMP.kmpMatcher("hello world", "xyz").isEmpty());
    }

    @Test
    @DisplayName("finds no match when the needle is longer than the haystack")
    void needleLongerThanHaystack() {
        assertTrue(KMP.kmpMatcher("abc", "abcd").isEmpty());
    }

    @Test
    @DisplayName("finds a needle equal to the haystack")
    void needleEqualsHaystack() {
        assertEquals(List.of(0), KMP.kmpMatcher("abc", "abc"));
    }

    @Test
    @DisplayName("finds a single occurrence")
    void singleOccurrence() {
        assertEquals(List.of(6), KMP.kmpMatcher("hello world", "world"));
    }

    @Test
    @DisplayName("finds matches at the start and end of the haystack")
    void startAndEnd() {
        assertEquals(List.of(0, 7), KMP.kmpMatcher("abc....abc", "abc"));
    }

    @Test
    @DisplayName("finds multiple occurrences")
    void multipleOccurrences() {
        assertEquals(List.of(0, 7, 14), KMP.kmpMatcher("abc....abc....abc", "abc"));
    }

    @Test
    @DisplayName("finds overlapping occurrences")
    void overlappingOccurrences() {
        assertEquals(List.of(0, 1, 2), KMP.kmpMatcher("aaaa", "aa"));
        assertEquals(List.of(0, 2), KMP.kmpMatcher("ababa", "aba"));
    }

    @Test
    @DisplayName("falls back on the prefix function after a partial match")
    void partialMatchFallback() {
        assertEquals(List.of(10), KMP.kmpMatcher("ABABDABACDABABCABAB", "ABABCABAB"));
    }

    @Test
    @DisplayName("matches case-sensitively")
    void caseSensitive() {
        assertEquals(List.of(4), KMP.kmpMatcher("ABC abc", "abc"));
    }

    @Test
    @DisplayName("finds a single character needle")
    void singleCharacterNeedle() {
        assertEquals(List.of(1, 3, 5), KMP.kmpMatcher("banana", "a"));
    }

    @Test
    @DisplayName("matches a naive search on a large random haystack")
    void largeRandomHaystack() {
        final Random random = new Random(42);
        final String haystack = randomString(random, 10_000);
        for (int i = 0; i < 50; i++) {
            final String needle = randomString(random, 1 + random.nextInt(6));
            assertEquals(naiveSearch(haystack, needle), KMP.kmpMatcher(haystack, needle), () -> "needle " + needle);
        }
    }

    private static String randomString(Random random, int length) {
        final StringBuilder builder = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            builder.append((char) ('a' + random.nextInt(3)));
        }
        return builder.toString();
    }

    private static List<Integer> naiveSearch(String haystack, String needle) {
        final List<Integer> occurrences = new ArrayList<>();
        for (int i = haystack.indexOf(needle); i >= 0; i = haystack.indexOf(needle, i + 1)) {
            occurrences.add(i);
        }
        return occurrences;
    }
}
