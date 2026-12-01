package com.javanibble.sort;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.javanibble.sort.utils.SortAlgorithm;
import com.javanibble.sort.utils.SortUtils;

@DisplayName("StalinSort")
class StalinSortTest {

    private SortAlgorithm stalinSort;

    @BeforeEach
    void setUp() {
        stalinSort = new StalinSort();
    }

    @Test
    @DisplayName("returns an empty array unchanged")
    void emptyArray() {
        final Integer[] input = {};
        assertSame(input, stalinSort.sort(input));
    }

    @Test
    @DisplayName("keeps a single element array")
    void singleElement() {
        assertArrayEquals(new Integer[] {1}, stalinSort.sort(new Integer[] {1}));
    }

    @Test
    @DisplayName("keeps every element of an already sorted array")
    void sortedArray() {
        assertArrayEquals(new Integer[] {1, 2, 3, 4, 5}, stalinSort.sort(new Integer[] {1, 2, 3, 4, 5}));
    }

    @Test
    @DisplayName("keeps only the first element of a reverse sorted array")
    void reverseSortedArray() {
        assertArrayEquals(new Integer[] {5}, stalinSort.sort(new Integer[] {5, 4, 3, 2, 1}));
    }

    @Test
    @DisplayName("drops the elements that are out of order")
    void unsortedArray() {
        assertArrayEquals(new Integer[] {3, 5, 7}, stalinSort.sort(new Integer[] {3, 5, 1, 4, 2, 7}));
    }

    @Test
    @DisplayName("keeps equal elements and drops smaller negative numbers")
    void duplicatesAndNegatives() {
        assertArrayEquals(new Integer[] {-1, 0, 2, 2, 7}, stalinSort.sort(new Integer[] {-1, 0, -3, 2, 2, 1, 7}));
    }

    @Test
    @DisplayName("drops the strings that are out of order")
    void strings() {
        assertArrayEquals(new String[] {"banana", "cherry"}, stalinSort.sort(new String[] {"banana", "apple", "cherry"}));
    }

    @Test
    @DisplayName("returns a new array sized to the kept elements")
    void returnsNewArray() {
        final Integer[] input = {2, 1, 3};
        final Integer[] result = stalinSort.sort(input);
        assertEquals(2, result.length);
        assertEquals(Integer[].class, result.getClass());
    }

    @Test
    @DisplayName("drops the elements of a list that are out of order")
    void list() {
        assertEquals(List.of(3, 4), stalinSort.sort(List.of(3, 1, 4, 2)));
    }

    @Test
    @DisplayName("returns a sorted subsequence of a large random array")
    void largeRandomArray() {
        final Integer[] input = new Random(42).ints(1_000, -500, 500).boxed().toArray(Integer[]::new);
        final Integer first = input[0];
        final Integer[] result = stalinSort.sort(input.clone());
        assertTrue(SortUtils.isSorted(result));
        assertEquals(first, result[0]);
    }
}
