package com.javanibble.sort;

import com.javanibble.sort.utils.SortAlgorithm;
import com.javanibble.sort.utils.SortUtils;

/**
 * Implementation of the Odd-Even Sort algorithm.
 *
 * <p>This algorithm was taken from the
 * <a href="https://github.com/TheAlgorithms/Java">TheAlgorithms/Java</a> repository.
 * See the original <a href="https://github.com/TheAlgorithms/Java/blob/master/src/main/java/com/thealgorithms/sorts/OddEvenSort.java">OddEvenSort</a> class.
 */
public final class OddEvenSort implements SortAlgorithm {

    /**
     * Sorts the given array using the Odd-Even Sort algorithm.
     *
     * @param <T> the type of elements in the array, which must implement the Comparable interface
     * @param array the array to be sorted
     * @return the sorted array
     */
    @Override
    public <T extends Comparable<T>> T[] sort(T[] array) {
        boolean sorted = false;
        while (!sorted) {
            sorted = performOddSort(array);
            sorted = performEvenSort(array) && sorted;
        }

        return array;
    }

    private <T extends Comparable<T>> boolean performOddSort(T[] array) {
        boolean sorted = true;
        for (int i = 1; i < array.length - 1; i += 2) {
            if (SortUtils.greater(array[i], array[i + 1])) {
                SortUtils.swap(array, i, i + 1);
                sorted = false;
            }
        }
        return sorted;
    }

    private <T extends Comparable<T>> boolean performEvenSort(T[] array) {
        boolean sorted = true;
        for (int i = 0; i < array.length - 1; i += 2) {
            if (SortUtils.greater(array[i], array[i + 1])) {
                SortUtils.swap(array, i, i + 1);
                sorted = false;
            }
        }
        return sorted;
    }
}
