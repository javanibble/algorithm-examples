package com.javanibble.sort;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Arrays;
import java.util.Random;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("CountingSort")
class CountingSortTest {

    @Test
    @DisplayName("sorts an empty array")
    void emptyArray() {
        assertArrayEquals(new int[] {}, CountingSort.sort(new int[] {}));
    }

    @Test
    @DisplayName("sorts a single element array")
    void singleElement() {
        assertArrayEquals(new int[] {1}, CountingSort.sort(new int[] {1}));
    }

    @Test
    @DisplayName("sorts an unsorted array")
    void unsortedArray() {
        assertArrayEquals(new int[] {1, 2, 3, 4, 5}, CountingSort.sort(new int[] {3, 5, 1, 4, 2}));
    }

    @Test
    @DisplayName("keeps an already sorted array sorted")
    void sortedArray() {
        assertArrayEquals(new int[] {1, 2, 3, 4, 5}, CountingSort.sort(new int[] {1, 2, 3, 4, 5}));
    }

    @Test
    @DisplayName("sorts a reverse sorted array")
    void reverseSortedArray() {
        assertArrayEquals(new int[] {1, 2, 3, 4, 5}, CountingSort.sort(new int[] {5, 4, 3, 2, 1}));
    }

    @Test
    @DisplayName("sorts an array with duplicates and negative numbers")
    void duplicatesAndNegatives() {
        assertArrayEquals(new int[] {-3, -1, 0, 2, 2, 7}, CountingSort.sort(new int[] {2, -1, 7, 0, 2, -3}));
    }

    @Test
    @DisplayName("sorts an array where all elements are equal")
    void allEqual() {
        assertArrayEquals(new int[] {4, 4, 4}, CountingSort.sort(new int[] {4, 4, 4}));
    }

    @Test
    @DisplayName("sorts a large random array")
    void largeRandomArray() {
        final int[] input = new Random(42).ints(1_000, -500, 500).toArray();
        final int[] expected = input.clone();
        Arrays.sort(expected);
        assertArrayEquals(expected, CountingSort.sort(input));
    }
}
