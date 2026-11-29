package com.javanibble.sort;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@DisplayName("InsertionSort")
class InsertionSortTest {

    private InsertionSort insertionSort;

    @BeforeEach
    void setUp() {
        insertionSort = new InsertionSort();
    }

    @Nested
    @DisplayName("sort(array)")
    class Sort {

        @Test
        @DisplayName("sorts an empty array")
        void emptyArray() {
            assertArrayEquals(new Integer[] {}, insertionSort.sort(new Integer[] {}));
        }

        @Test
        @DisplayName("sorts a single element array")
        void singleElement() {
            assertArrayEquals(new Integer[] {1}, insertionSort.sort(new Integer[] {1}));
        }

        @Test
        @DisplayName("sorts an unsorted array")
        void unsortedArray() {
            assertArrayEquals(new Integer[] {1, 2, 3, 4, 5}, insertionSort.sort(new Integer[] {3, 5, 1, 4, 2}));
        }

        @Test
        @DisplayName("keeps an already sorted array sorted")
        void sortedArray() {
            assertArrayEquals(new Integer[] {1, 2, 3, 4, 5}, insertionSort.sort(new Integer[] {1, 2, 3, 4, 5}));
        }

        @Test
        @DisplayName("sorts a reverse sorted array")
        void reverseSortedArray() {
            assertArrayEquals(new Integer[] {1, 2, 3, 4, 5}, insertionSort.sort(new Integer[] {5, 4, 3, 2, 1}));
        }

        @Test
        @DisplayName("sorts an array with duplicates and negative numbers")
        void duplicatesAndNegatives() {
            assertArrayEquals(new Integer[] {-3, -1, 0, 2, 2, 7},
                    insertionSort.sort(new Integer[] {2, -1, 7, 0, 2, -3}));
        }

        @Test
        @DisplayName("sorts an array of strings")
        void strings() {
            assertArrayEquals(new String[] {"apple", "banana", "cherry"},
                    insertionSort.sort(new String[] {"cherry", "apple", "banana"}));
        }

        @Test
        @DisplayName("is stable: equal elements keep their original order")
        void stable() {
            final Item a = new Item(1, "a");
            final Item b = new Item(0, "b");
            final Item c = new Item(1, "c");
            final Item d = new Item(0, "d");
            assertArrayEquals(new Item[] {b, d, a, c}, insertionSort.sort(new Item[] {a, b, c, d}));
        }

        @Test
        @DisplayName("sorts in place and returns the same array")
        void returnsSameArray() {
            final Integer[] input = {2, 1};
            assertSame(input, insertionSort.sort(input));
        }

        @Test
        @DisplayName("sorts a list")
        void list() {
            assertEquals(List.of(1, 2, 3), insertionSort.sort(List.of(3, 1, 2)));
        }
    }

    @Nested
    @DisplayName("sort(array, startIndex, endIndex)")
    class SortRange {

        @Test
        @DisplayName("sorts only the given range and leaves the rest untouched")
        void sortsOnlyRange() {
            assertArrayEquals(new Integer[] {9, 1, 3, 5, 0},
                    insertionSort.sort(new Integer[] {9, 5, 3, 1, 0}, 1, 4));
        }

        @Test
        @DisplayName("treats endIndex as exclusive")
        void endIndexExclusive() {
            assertArrayEquals(new Integer[] {2, 3, 1}, insertionSort.sort(new Integer[] {3, 2, 1}, 0, 2));
        }

        @Test
        @DisplayName("does nothing when startIndex >= endIndex")
        void emptyRange() {
            assertArrayEquals(new Integer[] {3, 2, 1}, insertionSort.sort(new Integer[] {3, 2, 1}, 2, 2));
        }

        @Test
        @DisplayName("returns null for a null array")
        void nullArray() {
            assertNull(insertionSort.sort((Integer[]) null, 0, 1));
        }
    }

    @Nested
    @DisplayName("sentinelSort(array)")
    class SentinelSort {

        @Test
        @DisplayName("sorts an unsorted array")
        void unsortedArray() {
            assertArrayEquals(new Integer[] {1, 2, 3, 4, 5},
                    insertionSort.sentinelSort(new Integer[] {3, 5, 1, 4, 2}));
        }

        @Test
        @DisplayName("sorts a reverse sorted array")
        void reverseSortedArray() {
            assertArrayEquals(new Integer[] {1, 2, 3, 4, 5},
                    insertionSort.sentinelSort(new Integer[] {5, 4, 3, 2, 1}));
        }

        @Test
        @DisplayName("sorts an array with duplicates and negative numbers")
        void duplicatesAndNegatives() {
            assertArrayEquals(new Integer[] {-3, -1, 0, 2, 2, 7},
                    insertionSort.sentinelSort(new Integer[] {2, -1, 7, 0, 2, -3}));
        }

        @Test
        @DisplayName("sorts a two element array")
        void twoElements() {
            assertArrayEquals(new Integer[] {1, 2}, insertionSort.sentinelSort(new Integer[] {2, 1}));
        }

        @Test
        @DisplayName("returns empty and single element arrays unchanged")
        void trivialArrays() {
            assertArrayEquals(new Integer[] {}, insertionSort.sentinelSort(new Integer[] {}));
            assertArrayEquals(new Integer[] {1}, insertionSort.sentinelSort(new Integer[] {1}));
        }

        @Test
        @DisplayName("returns null for a null array")
        void nullArray() {
            assertNull(insertionSort.sentinelSort((Integer[]) null));
        }
    }

    /** Compared by key only, so the label shows whether equal keys kept their order. */
    record Item(int key, String label) implements Comparable<Item> {
        @Override
        public int compareTo(Item other) {
            return Integer.compare(key, other.key);
        }
    }
}
