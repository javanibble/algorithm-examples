package com.javanibble.sort;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.Random;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("BeadSort")
class BeadSortTest {

    private BeadSort beadSort;

    @BeforeEach
    void setUp() {
        beadSort = new BeadSort();
    }

    @Test
    @DisplayName("sorts an empty array")
    void emptyArray() {
        assertArrayEquals(new int[] {}, beadSort.sort(new int[] {}));
    }

    @Test
    @DisplayName("sorts a single element array")
    void singleElement() {
        assertArrayEquals(new int[] {1}, beadSort.sort(new int[] {1}));
    }

    @Test
    @DisplayName("sorts an unsorted array")
    void unsortedArray() {
        assertArrayEquals(new int[] {1, 2, 3, 4, 5}, beadSort.sort(new int[] {3, 5, 1, 4, 2}));
    }

    @Test
    @DisplayName("keeps an already sorted array sorted")
    void sortedArray() {
        assertArrayEquals(new int[] {1, 2, 3, 4, 5}, beadSort.sort(new int[] {1, 2, 3, 4, 5}));
    }

    @Test
    @DisplayName("sorts a reverse sorted array")
    void reverseSortedArray() {
        assertArrayEquals(new int[] {1, 2, 3, 4, 5}, beadSort.sort(new int[] {5, 4, 3, 2, 1}));
    }

    @Test
    @DisplayName("sorts an array with duplicates and zero")
    void duplicatesAndZero() {
        assertArrayEquals(new int[] {0, 2, 2, 7, 8, 8}, beadSort.sort(new int[] {8, 2, 7, 0, 2, 8}));
    }

    @Test
    @DisplayName("sorts an array of zeros")
    void allZeros() {
        assertArrayEquals(new int[] {0, 0, 0}, beadSort.sort(new int[] {0, 0, 0}));
    }

    @Test
    @DisplayName("rejects an array with negative numbers")
    void negativeNumbers() {
        assertThrows(IllegalArgumentException.class, () -> beadSort.sort(new int[] {3, -1, 2}));
    }

    @Test
    @DisplayName("sorts a large random array")
    void largeRandomArray() {
        final int[] input = new Random(42).ints(500, 0, 100).toArray();
        final int[] expected = input.clone();
        Arrays.sort(expected);
        assertArrayEquals(expected, beadSort.sort(input));
    }
}
