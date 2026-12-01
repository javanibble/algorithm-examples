package com.javanibble.sort;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.Arrays;
import java.util.Random;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("DarkSort")
class DarkSortTest {

    private DarkSort darkSort;

    @BeforeEach
    void setUp() {
        darkSort = new DarkSort();
    }

    @Test
    @DisplayName("returns null for a null array")
    void nullArray() {
        assertNull(darkSort.sort(null));
    }

    @Test
    @DisplayName("sorts an empty array")
    void emptyArray() {
        assertArrayEquals(new Integer[] {}, darkSort.sort(new Integer[] {}));
    }

    @Test
    @DisplayName("sorts a single element array")
    void singleElement() {
        assertArrayEquals(new Integer[] {1}, darkSort.sort(new Integer[] {1}));
    }

    @Test
    @DisplayName("sorts an unsorted array")
    void unsortedArray() {
        assertArrayEquals(new Integer[] {1, 2, 3, 4, 5}, darkSort.sort(new Integer[] {3, 5, 1, 4, 2}));
    }

    @Test
    @DisplayName("keeps an already sorted array sorted")
    void sortedArray() {
        assertArrayEquals(new Integer[] {1, 2, 3, 4, 5}, darkSort.sort(new Integer[] {1, 2, 3, 4, 5}));
    }

    @Test
    @DisplayName("sorts a reverse sorted array")
    void reverseSortedArray() {
        assertArrayEquals(new Integer[] {1, 2, 3, 4, 5}, darkSort.sort(new Integer[] {5, 4, 3, 2, 1}));
    }

    @Test
    @DisplayName("sorts an array with duplicates and zero")
    void duplicatesAndZero() {
        assertArrayEquals(new Integer[] {0, 2, 2, 7, 8, 8}, darkSort.sort(new Integer[] {8, 2, 7, 0, 2, 8}));
    }

    @Test
    @DisplayName("sorts in place and returns the same array")
    void returnsSameArray() {
        final Integer[] input = {2, 1};
        assertSame(input, darkSort.sort(input));
    }

    @Test
    @DisplayName("sorts a large random array")
    void largeRandomArray() {
        final Integer[] input = new Random(42).ints(1_000, 0, 1_000).boxed().toArray(Integer[]::new);
        final Integer[] expected = input.clone();
        Arrays.sort(expected);
        assertArrayEquals(expected, darkSort.sort(input));
    }
}
