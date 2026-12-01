package com.javanibble.sort;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.Random;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("LinkListSort")
class LinkListSortTest {

    @ParameterizedTest(name = "option {0}")
    @ValueSource(ints = {1, 2, 3})
    @DisplayName("sorts an empty array")
    void emptyArray(int option) {
        final int[] input = {};
        assertTrue(LinkListSort.isSorted(input, option));
        assertArrayEquals(new int[] {}, input);
    }

    @ParameterizedTest(name = "option {0}")
    @ValueSource(ints = {1, 2, 3})
    @DisplayName("sorts a single element array")
    void singleElement(int option) {
        final int[] input = {1};
        assertTrue(LinkListSort.isSorted(input, option));
        assertArrayEquals(new int[] {1}, input);
    }

    @ParameterizedTest(name = "option {0}")
    @ValueSource(ints = {1, 2, 3})
    @DisplayName("sorts the documented example array in place")
    void documentedExample(int option) {
        final int[] input = {89, 56, 98, 123, 26, 75, 12, 40, 39, 68, 91};
        assertTrue(LinkListSort.isSorted(input, option));
        assertArrayEquals(new int[] {12, 26, 39, 40, 56, 68, 75, 89, 91, 98, 123}, input);
    }

    @ParameterizedTest(name = "option {0}")
    @ValueSource(ints = {1, 2, 3})
    @DisplayName("sorts an array with duplicates and negative numbers in place")
    void duplicatesAndNegatives(int option) {
        final int[] input = {2, -1, 7, 0, 2, -3};
        assertTrue(LinkListSort.isSorted(input, option));
        assertArrayEquals(new int[] {-3, -1, 0, 2, 2, 7}, input);
    }

    @ParameterizedTest(name = "option {0}")
    @ValueSource(ints = {1, 2, 3})
    @DisplayName("sorts a large random array in place")
    void largeRandomArray(int option) {
        final int[] input = new Random(42).ints(1_000, -500, 500).toArray();
        final int[] expected = input.clone();
        Arrays.sort(expected);
        assertTrue(LinkListSort.isSorted(input, option));
        assertArrayEquals(expected, input);
    }

    @Test
    @DisplayName("returns false for an unknown option")
    void unknownOption() {
        assertFalse(LinkListSort.isSorted(new int[] {3, 1, 2}, 4));
    }
}
