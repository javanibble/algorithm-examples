package com.javanibble.sort;

import com.javanibble.sort.utils.SortAlgorithm;
import com.javanibble.sort.utils.SortUtils;

/**
 * Implementation of the Comb Sort algorithm.
 *
 * <p>This algorithm was taken from the
 * <a href="https://github.com/TheAlgorithms/Java">TheAlgorithms/Java</a> repository.
 * See the original <a href="https://github.com/TheAlgorithms/Java/blob/master/src/main/java/com/thealgorithms/sorts/CombSort.java">CombSort</a> class.
 */
class CombSort implements SortAlgorithm {
    private static final double SHRINK_FACTOR = 1.3;

    /**
     * Method to find the next gap
     *
     * @param gap the current gap
     * @return the next gap value
     */
    private int getNextGap(int gap) {
        gap = (int) (gap / SHRINK_FACTOR);
        return Math.max(gap, 1);
    }

    /**
     * Method to sort the array using CombSort
     *
     * @param arr the array to be sorted
     * @param <T> the type of elements in the array
     * @return the sorted array
     */
    @Override
    public <T extends Comparable<T>> T[] sort(T[] arr) {
        int gap = arr.length;
        boolean swapped = true;

        while (gap != 1 || swapped) {
            gap = getNextGap(gap);
            swapped = performSwaps(arr, gap);
        }

        return arr;
    }

    /**
     * Method to perform the swapping of elements in the array based on the current gap
     *
     * @param arr the array to be sorted
     * @param gap the current gap
     * @param <T> the type of elements in the array
     * @return true if a swap occurred, false otherwise
     */
    private <T extends Comparable<T>> boolean performSwaps(final T[] arr, final int gap) {
        boolean swapped = false;

        for (int i = 0; i < arr.length - gap; i++) {
            if (SortUtils.less(arr[i + gap], arr[i])) {
                SortUtils.swap(arr, i, i + gap);
                swapped = true;
            }
        }

        return swapped;
    }
}
