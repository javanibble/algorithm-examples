package com.javanibble.sort;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.Random;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("PigeonholeSort")
class PigeonholeSortTest {

    @Test
    @DisplayName("sorts an empty array")
    void emptyArray() {
        assertArrayEquals(new int[] {}, PigeonholeSort.sort(new int[] {}));
    }

    @Test
    @DisplayName("sorts a single element array")
    void singleElement() {
        assertArrayEquals(new int[] {1}, PigeonholeSort.sort(new int[] {1}));
    }

    @Test
    @DisplayName("sorts an unsorted array")
    void unsortedArray() {
        assertArrayEquals(new int[] {1, 2, 3, 4, 5}, PigeonholeSort.sort(new int[] {3, 5, 1, 4, 2}));
    }

    @Test
    @DisplayName("keeps an already sorted array sorted")
    void sortedArray() {
        assertArrayEquals(new int[] {1, 2, 3, 4, 5}, PigeonholeSort.sort(new int[] {1, 2, 3, 4, 5}));
    }

    @Test
    @DisplayName("sorts a reverse sorted array")
    void reverseSortedArray() {
        assertArrayEquals(new int[] {1, 2, 3, 4, 5}, PigeonholeSort.sort(new int[] {5, 4, 3, 2, 1}));
    }

    @Test
    @DisplayName("sorts an array with duplicates and zero")
    void duplicatesAndZero() {
        assertArrayEquals(new int[] {0, 2, 2, 7, 8, 8}, PigeonholeSort.sort(new int[] {8, 2, 7, 0, 2, 8}));
    }

    @Test
    @DisplayName("sorts in place and returns the same array")
    void returnsSameArray() {
        final int[] input = {2, 1};
        assertSame(input, PigeonholeSort.sort(input));
    }

    @Test
    @DisplayName("rejects an array with negative numbers")
    void negativeNumbers() {
        assertThrows(IllegalArgumentException.class, () -> PigeonholeSort.sort(new int[] {3, -1, 2}));
    }

    @Test
    @DisplayName("sorts a large random array")
    void largeRandomArray() {
        final int[] input = new Random(42).ints(1_000, 0, 1_000).toArray();
        final int[] expected = input.clone();
        Arrays.sort(expected);
        assertArrayEquals(expected, PigeonholeSort.sort(input));
    }
}
