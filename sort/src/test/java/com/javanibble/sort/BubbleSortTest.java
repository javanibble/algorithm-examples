package com.javanibble.sort;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.javanibble.sort.utils.SortAlgorithm;

@DisplayName("BubbleSort")
class BubbleSortTest {

    private SortAlgorithm bubbleSort;

    @BeforeEach
    void setUp() {
        bubbleSort = new BubbleSort();
    }

    @Test
    @DisplayName("sorts an empty array")
    void emptyArray() {
        assertArrayEquals(new Integer[] {}, bubbleSort.sort(new Integer[] {}));
    }

    @Test
    @DisplayName("sorts a single element array")
    void singleElement() {
        assertArrayEquals(new Integer[] {1}, bubbleSort.sort(new Integer[] {1}));
    }

    @Test
    @DisplayName("sorts an unsorted array")
    void unsortedArray() {
        assertArrayEquals(new Integer[] {1, 2, 3, 4, 5}, bubbleSort.sort(new Integer[] {3, 5, 1, 4, 2}));
    }

    @Test
    @DisplayName("keeps an already sorted array sorted")
    void sortedArray() {
        assertArrayEquals(new Integer[] {1, 2, 3, 4, 5}, bubbleSort.sort(new Integer[] {1, 2, 3, 4, 5}));
    }

    @Test
    @DisplayName("sorts a reverse sorted array")
    void reverseSortedArray() {
        assertArrayEquals(new Integer[] {1, 2, 3, 4, 5}, bubbleSort.sort(new Integer[] {5, 4, 3, 2, 1}));
    }

    @Test
    @DisplayName("sorts an array with duplicates and negative numbers")
    void duplicatesAndNegatives() {
        assertArrayEquals(new Integer[] {-3, -1, 0, 2, 2, 7}, bubbleSort.sort(new Integer[] {2, -1, 7, 0, 2, -3}));
    }

    @Test
    @DisplayName("sorts an array of strings")
    void strings() {
        assertArrayEquals(new String[] {"apple", "banana", "cherry"},
                bubbleSort.sort(new String[] {"cherry", "apple", "banana"}));
    }

    @Test
    @DisplayName("is stable: equal elements keep their original order")
    void stable() {
        final Item a = new Item(1, "a");
        final Item b = new Item(0, "b");
        final Item c = new Item(1, "c");
        final Item d = new Item(0, "d");
        assertArrayEquals(new Item[] {b, d, a, c}, bubbleSort.sort(new Item[] {a, b, c, d}));
    }

    @Test
    @DisplayName("sorts in place and returns the same array")
    void returnsSameArray() {
        final Integer[] input = {2, 1};
        assertSame(input, bubbleSort.sort(input));
    }

    @Test
    @DisplayName("sorts a list")
    void list() {
        assertEquals(List.of(1, 2, 3), bubbleSort.sort(List.of(3, 1, 2)));
    }

    /** Compared by key only, so the label shows whether equal keys kept their order. */
    record Item(int key, String label) implements Comparable<Item> {
        @Override
        public int compareTo(Item other) {
            return Integer.compare(key, other.key);
        }
    }
}
