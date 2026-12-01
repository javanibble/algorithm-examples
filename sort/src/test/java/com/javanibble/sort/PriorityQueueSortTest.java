package com.javanibble.sort;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.Arrays;
import java.util.Random;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("PriorityQueueSort")
class PriorityQueueSortTest {

    @Test
    @DisplayName("returns null for a null array")
    void nullArray() {
        assertNull(PriorityQueueSort.sort(null));
    }

    @Test
    @DisplayName("sorts an empty array")
    void emptyArray() {
        assertArrayEquals(new int[] {}, PriorityQueueSort.sort(new int[] {}));
    }

    @Test
    @DisplayName("sorts a single element array")
    void singleElement() {
        assertArrayEquals(new int[] {1}, PriorityQueueSort.sort(new int[] {1}));
    }

    @Test
    @DisplayName("sorts an unsorted array")
    void unsortedArray() {
        assertArrayEquals(new int[] {1, 2, 4, 7, 9}, PriorityQueueSort.sort(new int[] {7, 2, 9, 4, 1}));
    }

    @Test
    @DisplayName("keeps an already sorted array sorted")
    void sortedArray() {
        assertArrayEquals(new int[] {1, 2, 3, 4, 5}, PriorityQueueSort.sort(new int[] {1, 2, 3, 4, 5}));
    }

    @Test
    @DisplayName("sorts a reverse sorted array")
    void reverseSortedArray() {
        assertArrayEquals(new int[] {1, 2, 3, 4, 5}, PriorityQueueSort.sort(new int[] {5, 4, 3, 2, 1}));
    }

    @Test
    @DisplayName("sorts an array with duplicates and negative numbers")
    void duplicatesAndNegatives() {
        assertArrayEquals(new int[] {-3, -1, 0, 2, 2, 7}, PriorityQueueSort.sort(new int[] {2, -1, 7, 0, 2, -3}));
    }

    @Test
    @DisplayName("sorts in place and returns the same array")
    void returnsSameArray() {
        final int[] input = {2, 1};
        assertSame(input, PriorityQueueSort.sort(input));
    }

    @Test
    @DisplayName("sorts a large random array")
    void largeRandomArray() {
        final int[] input = new Random(42).ints(1_000, -500, 500).toArray();
        final int[] expected = input.clone();
        Arrays.sort(expected);
        assertArrayEquals(expected, PriorityQueueSort.sort(input));
    }
}
