package com.javanibble.sort;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.stream.IntStream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("WiggleSort")
class WiggleSortTest {

    private WiggleSort wiggleSort;

    @BeforeEach
    void setUp() {
        wiggleSort = new WiggleSort();
    }

    @Test
    @DisplayName("sorts a single element array")
    void singleElement() {
        assertArrayEquals(new Integer[] {1}, wiggleSort.sort(new Integer[] {1}));
    }

    @Test
    @DisplayName("wiggle sorts an even length array with duplicates")
    void evenLengthWithDuplicates() {
        assertWiggleSorted(new Integer[] {1, 5, 1, 1, 6, 4});
    }

    @Test
    @DisplayName("wiggle sorts an odd length array")
    void oddLength() {
        assertWiggleSorted(new Integer[] {1, 2, 3, 4, 5});
    }

    @Test
    @DisplayName("wiggle sorts an array with negative numbers")
    void negatives() {
        assertWiggleSorted(new Integer[] {-3, 2, -1, 0, 2, -3, 1});
    }

    @Test
    @DisplayName("wiggle sorts an odd length array where the median is the smallest value")
    void medianIsSmallest() {
        assertArrayEquals(new Integer[] {1, 2, 1}, wiggleSort.sort(new Integer[] {1, 1, 2}));
    }

    @Test
    @DisplayName("wiggle sorts an array of strings")
    void strings() {
        final String[] result = wiggleSort.sort(new String[] {"apple", "banana", "cherry", "date"});
        for (int i = 1; i < result.length; i += 2) {
            assertTrue(result[i].compareTo(result[i - 1]) > 0);
            assertTrue(i + 1 >= result.length || result[i].compareTo(result[i + 1]) > 0);
        }
    }

    @Test
    @DisplayName("sorts in place and returns the same array")
    void returnsSameArray() {
        final Integer[] input = {2, 1};
        assertSame(input, wiggleSort.sort(input));
    }

    @Test
    @DisplayName("rejects an odd length array whose repeated median is not the smallest value")
    void notWiggleSortableOdd() {
        assertThrows(IllegalArgumentException.class, () -> wiggleSort.sort(new Integer[] {1, 2, 2}));
    }

    @Test
    @DisplayName("rejects an array where more than half the values are equal")
    void tooManyEqualValues() {
        assertThrows(IllegalArgumentException.class, () -> wiggleSort.sort(new Integer[] {1, 1, 1, 2}));
    }

    @Test
    @DisplayName("wiggle sorts a large random array")
    void largeRandomArray() {
        final List<Integer> values = new ArrayList<>(IntStream.range(0, 1_000).boxed().toList());
        Collections.shuffle(values, new Random(42));
        assertWiggleSorted(values.toArray(Integer[]::new));
    }

    /**
     * Sorts a copy of the input and asserts that every odd-indexed element is strictly greater
     * than its neighbours, and that no elements were lost or added.
     */
    private void assertWiggleSorted(Integer[] input) {
        final Integer[] result = wiggleSort.sort(input.clone());
        for (int i = 1; i < result.length; i += 2) {
            final int index = i;
            assertTrue(result[i] > result[i - 1], () -> "not wiggle sorted at " + index + ": " + Arrays.toString(result));
            assertTrue(i + 1 >= result.length || result[i] > result[i + 1],
                    () -> "not wiggle sorted at " + index + ": " + Arrays.toString(result));
        }
        final Integer[] sortedInput = input.clone();
        final Integer[] sortedResult = result.clone();
        Arrays.sort(sortedInput);
        Arrays.sort(sortedResult);
        assertArrayEquals(sortedInput, sortedResult);
    }
}
