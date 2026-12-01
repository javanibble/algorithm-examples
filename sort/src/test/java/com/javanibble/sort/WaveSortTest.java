package com.javanibble.sort;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.Random;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("WaveSort")
class WaveSortTest {

    private WaveSort waveSort;

    @BeforeEach
    void setUp() {
        waveSort = new WaveSort();
    }

    @Test
    @DisplayName("sorts an empty array")
    void emptyArray() {
        assertArrayEquals(new Integer[] {}, waveSort.sort(new Integer[] {}));
    }

    @Test
    @DisplayName("sorts a single element array")
    void singleElement() {
        assertArrayEquals(new Integer[] {1}, waveSort.sort(new Integer[] {1}));
    }

    @Test
    @DisplayName("wave sorts an ascending array")
    void ascendingArray() {
        assertArrayEquals(new Integer[] {2, 1, 4, 3}, waveSort.sort(new Integer[] {1, 2, 3, 4}));
    }

    @Test
    @DisplayName("wave sorts an array with duplicates and negative numbers")
    void duplicatesAndNegatives() {
        final Integer[] input = {2, -1, 7, 0, 2, -3, 5};
        final Integer[] result = waveSort.sort(input.clone());
        assertTrue(waveSort.isWaveSorted(result));
        assertSameElements(input, result);
    }

    @Test
    @DisplayName("wave sorts an array of strings")
    void strings() {
        final String[] result = waveSort.sort(new String[] {"apple", "banana", "cherry", "date"});
        assertTrue(waveSort.isWaveSorted(result));
    }

    @Test
    @DisplayName("sorts in place and returns the same array")
    void returnsSameArray() {
        final Integer[] input = {1, 2};
        assertSame(input, waveSort.sort(input));
    }

    @Test
    @DisplayName("detects whether an array is wave sorted")
    void isWaveSorted() {
        assertTrue(waveSort.isWaveSorted(new Integer[] {3, 1, 4, 2, 5}));
        assertFalse(waveSort.isWaveSorted(new Integer[] {1, 2, 3, 4}));
    }

    @Test
    @DisplayName("wave sorts a large random array")
    void largeRandomArray() {
        final Integer[] input = new Random(42).ints(1_000, -500, 500).boxed().toArray(Integer[]::new);
        final Integer[] result = waveSort.sort(input.clone());
        assertTrue(waveSort.isWaveSorted(result));
        assertSameElements(input, result);
    }

    private static void assertSameElements(Integer[] expected, Integer[] actual) {
        final Integer[] sortedExpected = expected.clone();
        final Integer[] sortedActual = actual.clone();
        Arrays.sort(sortedExpected);
        Arrays.sort(sortedActual);
        assertArrayEquals(sortedExpected, sortedActual);
    }
}
