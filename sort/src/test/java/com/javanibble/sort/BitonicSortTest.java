package com.javanibble.sort;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.javanibble.sort.utils.SortAlgorithm;

@DisplayName("BitonicSort")
class BitonicSortTest {

    private SortAlgorithm bitonicSort;

    @BeforeEach
    void setUp() {
        bitonicSort = new BitonicSort();
    }

    @Test
    @DisplayName("sorts an empty array")
    void emptyArray() {
        assertArrayEquals(new Integer[] {}, bitonicSort.sort(new Integer[] {}));
    }

    @Test
    @DisplayName("sorts a single element array")
    void singleElement() {
        assertArrayEquals(new Integer[] {1}, bitonicSort.sort(new Integer[] {1}));
    }

    @Test
    @DisplayName("sorts an unsorted array")
    void unsortedArray() {
        assertArrayEquals(new Integer[] {1, 2, 3, 4, 5}, bitonicSort.sort(new Integer[] {3, 5, 1, 4, 2}));
    }

    @Test
    @DisplayName("keeps an already sorted array sorted")
    void sortedArray() {
        assertArrayEquals(new Integer[] {1, 2, 3, 4, 5}, bitonicSort.sort(new Integer[] {1, 2, 3, 4, 5}));
    }

    @Test
    @DisplayName("sorts a reverse sorted array")
    void reverseSortedArray() {
        assertArrayEquals(new Integer[] {1, 2, 3, 4, 5}, bitonicSort.sort(new Integer[] {5, 4, 3, 2, 1}));
    }

    @Test
    @DisplayName("sorts an array with duplicates and negative numbers")
    void duplicatesAndNegatives() {
        assertArrayEquals(new Integer[] {-3, -1, 0, 2, 2, 7}, bitonicSort.sort(new Integer[] {2, -1, 7, 0, 2, -3}));
    }

    @Test
    @DisplayName("sorts an array of strings")
    void strings() {
        assertArrayEquals(new String[] {"apple", "banana", "cherry"},
                bitonicSort.sort(new String[] {"cherry", "apple", "banana"}));
    }

    @Test
    @DisplayName("returns a new sorted array and leaves the input unchanged")
    void returnsNewArray() {
        final Integer[] input = {3, 1, 2};
        final Integer[] result = bitonicSort.sort(input);
        assertNotSame(input, result);
        assertArrayEquals(new Integer[] {1, 2, 3}, result);
        assertArrayEquals(new Integer[] {3, 1, 2}, input);
    }

    @Test
    @DisplayName("rejects a null array")
    void nullArray() {
        assertThrows(IllegalArgumentException.class, () -> bitonicSort.sort((Integer[]) null));
    }

    @Test
    @DisplayName("sorts a list")
    void list() {
        assertEquals(List.of(1, 2, 3), bitonicSort.sort(List.of(3, 1, 2)));
    }

    @Test
    @DisplayName("sorts a large random array")
    void largeRandomArray() {
        final Integer[] input = new Random(42).ints(1_000, -500, 500).boxed().toArray(Integer[]::new);
        final Integer[] expected = input.clone();
        Arrays.sort(expected);
        assertArrayEquals(expected, bitonicSort.sort(input));
    }
}
