package com.javanibble.sort;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.javanibble.sort.utils.SortAlgorithm;

@DisplayName("SpreadSort")
class SpreadSortTest {

    private SortAlgorithm spreadSort;

    @BeforeEach
    void setUp() {
        spreadSort = new SpreadSort();
    }

    @Test
    @DisplayName("sorts an empty array")
    void emptyArray() {
        assertArrayEquals(new Integer[] {}, spreadSort.sort(new Integer[] {}));
    }

    @Test
    @DisplayName("sorts a single element array")
    void singleElement() {
        assertArrayEquals(new Integer[] {1}, spreadSort.sort(new Integer[] {1}));
    }

    @Test
    @DisplayName("sorts an unsorted array")
    void unsortedArray() {
        assertArrayEquals(new Integer[] {1, 2, 3, 4, 5}, spreadSort.sort(new Integer[] {3, 5, 1, 4, 2}));
    }

    @Test
    @DisplayName("keeps an already sorted array sorted")
    void sortedArray() {
        assertArrayEquals(new Integer[] {1, 2, 3, 4, 5}, spreadSort.sort(new Integer[] {1, 2, 3, 4, 5}));
    }

    @Test
    @DisplayName("sorts a reverse sorted array")
    void reverseSortedArray() {
        assertArrayEquals(new Integer[] {1, 2, 3, 4, 5}, spreadSort.sort(new Integer[] {5, 4, 3, 2, 1}));
    }

    @Test
    @DisplayName("sorts an array with duplicates and negative numbers")
    void duplicatesAndNegatives() {
        assertArrayEquals(new Integer[] {-3, -1, 0, 2, 2, 7}, spreadSort.sort(new Integer[] {2, -1, 7, 0, 2, -3}));
    }

    @Test
    @DisplayName("sorts an array of strings")
    void strings() {
        assertArrayEquals(new String[] {"apple", "banana", "cherry"},
                spreadSort.sort(new String[] {"cherry", "apple", "banana"}));
    }

    @Test
    @DisplayName("sorts in place and returns the same array")
    void returnsSameArray() {
        final Integer[] input = {2, 1};
        assertSame(input, spreadSort.sort(input));
    }

    @Test
    @DisplayName("sorts a list")
    void list() {
        assertEquals(List.of(1, 2, 3), spreadSort.sort(List.of(3, 1, 2)));
    }

    @Test
    @DisplayName("sorts a large random array")
    void largeRandomArray() {
        final Integer[] input = new Random(42).ints(1_000, -500, 500).boxed().toArray(Integer[]::new);
        final Integer[] expected = input.clone();
        Arrays.sort(expected);
        assertArrayEquals(expected, spreadSort.sort(input));
    }

    @Test
    @DisplayName("sorts with custom parameters")
    void customParameters() {
        final Integer[] input = new Random(7).ints(200, -100, 100).boxed().toArray(Integer[]::new);
        final Integer[] expected = input.clone();
        Arrays.sort(expected);
        assertArrayEquals(expected, new SpreadSort(4, 2, 3).sort(input));
    }

    @Test
    @DisplayName("rejects parameters outside their allowed ranges")
    void invalidParameters() {
        assertThrows(IllegalArgumentException.class, () -> new SpreadSort(0, 16, 2));
        assertThrows(IllegalArgumentException.class, () -> new SpreadSort(16, 1_001, 2));
        assertThrows(IllegalArgumentException.class, () -> new SpreadSort(16, 16, 101));
    }
}
