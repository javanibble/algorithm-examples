package com.javanibble.sort;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.javanibble.sort.utils.SortAlgorithm;

@DisplayName("DualPivotQuickSort")
class DualPivotQuickSortTest {

    private SortAlgorithm dualPivotQuickSort;

    @BeforeEach
    void setUp() {
        dualPivotQuickSort = new DualPivotQuickSort();
    }

    @Test
    @DisplayName("sorts an empty array")
    void emptyArray() {
        assertArrayEquals(new Integer[] {}, dualPivotQuickSort.sort(new Integer[] {}));
    }

    @Test
    @DisplayName("sorts a single element array")
    void singleElement() {
        assertArrayEquals(new Integer[] {1}, dualPivotQuickSort.sort(new Integer[] {1}));
    }

    @Test
    @DisplayName("sorts an unsorted array")
    void unsortedArray() {
        assertArrayEquals(new Integer[] {1, 2, 3, 4, 5}, dualPivotQuickSort.sort(new Integer[] {3, 5, 1, 4, 2}));
    }

    @Test
    @DisplayName("keeps an already sorted array sorted")
    void sortedArray() {
        assertArrayEquals(new Integer[] {1, 2, 3, 4, 5}, dualPivotQuickSort.sort(new Integer[] {1, 2, 3, 4, 5}));
    }

    @Test
    @DisplayName("sorts a reverse sorted array")
    void reverseSortedArray() {
        assertArrayEquals(new Integer[] {1, 2, 3, 4, 5}, dualPivotQuickSort.sort(new Integer[] {5, 4, 3, 2, 1}));
    }

    @Test
    @DisplayName("sorts an array with duplicates and negative numbers")
    void duplicatesAndNegatives() {
        assertArrayEquals(new Integer[] {-3, -1, 0, 2, 2, 7}, dualPivotQuickSort.sort(new Integer[] {2, -1, 7, 0, 2, -3}));
    }

    @Test
    @DisplayName("sorts an array of strings")
    void strings() {
        assertArrayEquals(new String[] {"apple", "banana", "cherry"},
                dualPivotQuickSort.sort(new String[] {"cherry", "apple", "banana"}));
    }

    @Test
    @DisplayName("sorts in place and returns the same array")
    void returnsSameArray() {
        final Integer[] input = {2, 1};
        assertSame(input, dualPivotQuickSort.sort(input));
    }

    @Test
    @DisplayName("sorts a list")
    void list() {
        assertEquals(List.of(1, 2, 3), dualPivotQuickSort.sort(List.of(3, 1, 2)));
    }

    @Test
    @DisplayName("sorts a large random array")
    void largeRandomArray() {
        final Integer[] input = new Random(42).ints(1_000, -500, 500).boxed().toArray(Integer[]::new);
        final Integer[] expected = input.clone();
        Arrays.sort(expected);
        assertArrayEquals(expected, dualPivotQuickSort.sort(input));
    }
}
