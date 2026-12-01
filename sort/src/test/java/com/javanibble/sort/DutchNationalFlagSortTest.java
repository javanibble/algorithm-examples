package com.javanibble.sort;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.Random;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("DutchNationalFlagSort")
class DutchNationalFlagSortTest {

    private DutchNationalFlagSort dutchNationalFlagSort;

    @BeforeEach
    void setUp() {
        dutchNationalFlagSort = new DutchNationalFlagSort();
    }

    @Test
    @DisplayName("sorts an empty array")
    void emptyArray() {
        assertArrayEquals(new Integer[] {}, dutchNationalFlagSort.sort(new Integer[] {}));
    }

    @Test
    @DisplayName("sorts a single element array")
    void singleElement() {
        assertArrayEquals(new Integer[] {1}, dutchNationalFlagSort.sort(new Integer[] {1}));
    }

    @Test
    @DisplayName("sorts an array of three distinct values")
    void threeDistinctValues() {
        assertArrayEquals(new Integer[] {0, 0, 1, 1, 2, 2}, dutchNationalFlagSort.sort(new Integer[] {2, 0, 1, 2, 1, 0}));
    }

    @Test
    @DisplayName("sorts an array of three distinct strings")
    void threeDistinctStrings() {
        assertArrayEquals(new String[] {"blue", "blue", "red", "white", "white"},
                dutchNationalFlagSort.sort(new String[] {"white", "blue", "red", "white", "blue"}));
    }

    @Test
    @DisplayName("partitions around an intended middle value")
    void intendedMiddle() {
        final Integer[] result = dutchNationalFlagSort.sort(new Integer[] {5, 1, 9, 3, 7, 3, 2}, 3);
        assertPartitioned(result, 3);
        assertArrayEquals(new Integer[] {1, 2, 3, 3, 5, 7, 9}, sorted(result));
    }

    @Test
    @DisplayName("partitions around an intended middle value that is not in the array")
    void intendedMiddleNotPresent() {
        final Integer[] result = dutchNationalFlagSort.sort(new Integer[] {8, 2, 6, 4}, 5);
        assertPartitioned(result, 5);
    }

    @Test
    @DisplayName("sorts in place and returns the same array")
    void returnsSameArray() {
        final Integer[] input = {2, 1};
        assertSame(input, dutchNationalFlagSort.sort(input));
    }

    @Test
    @DisplayName("sorts a large random array of three distinct values")
    void largeRandomArray() {
        final Integer[] input = new Random(42).ints(1_000, 0, 3).boxed().toArray(Integer[]::new);
        final Integer[] expected = sorted(input);
        assertArrayEquals(expected, dutchNationalFlagSort.sort(input, 1));
    }

    private static void assertPartitioned(Integer[] array, int middle) {
        int i = 0;
        while (i < array.length && array[i] < middle) {
            i++;
        }
        while (i < array.length && array[i] == middle) {
            i++;
        }
        while (i < array.length && array[i] > middle) {
            i++;
        }
        assertTrue(i == array.length, () -> "not partitioned around " + middle + ": " + Arrays.toString(array));
    }

    private static Integer[] sorted(Integer[] array) {
        final Integer[] copy = array.clone();
        Arrays.sort(copy);
        return copy;
    }
}
