package com.javanibble.sort;

import static com.javanibble.sort.utils.SortUtils.less;

import com.javanibble.sort.utils.SortAlgorithm;

/**
 * Generic merge sort algorithm.
 *
 * <p>This algorithm was taken from the
 * <a href="https://github.com/TheAlgorithms/Java">TheAlgorithms/Java</a> repository.
 * See the original <a href="https://github.com/TheAlgorithms/Java/blob/master/src/main/java/com/thealgorithms/sorts/MergeSort.java">MergeSort</a> class.
 *
 * @see SortAlgorithm
 */
@SuppressWarnings("rawtypes")
class MergeSort implements SortAlgorithm {

    private Comparable[] tempArray;

    /**
     * Generic merge sort algorithm.
     *
     * Time Complexity:
     * - Best case: O(n log n)
     * - Average case: O(n log n)
     * - Worst case: O(n log n)
     *
     * Space Complexity: O(n) – requires auxiliary array for merging.
     *
     * @see SortAlgorithm
     */
    @Override
    public <T extends Comparable<T>> T[] sort(T[] unsorted) {
        tempArray = new Comparable[unsorted.length];
        doSort(unsorted, 0, unsorted.length - 1);
        return unsorted;
    }

    /**
     * @param arr the array to be sorted.
     * @param left the first index of the array.
     * @param right the last index of the array.
     */
    private <T extends Comparable<T>> void doSort(T[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) >>> 1;
            doSort(arr, left, mid);
            doSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    /**
     * Merges two parts of an array.
     *
     * @param arr the array to be merged.
     * @param left the first index of the array.
     * @param mid the middle index of the array.
     * @param right the last index of the array merges two parts of an array in
     * increasing order.
     */
    @SuppressWarnings("unchecked")
    private <T extends Comparable<T>> void merge(T[] arr, int left, int mid, int right) {
        int i = left;
        int j = mid + 1;
        System.arraycopy(arr, left, tempArray, left, right + 1 - left);

        for (int k = left; k <= right; k++) {
            if (j > right) {
                arr[k] = (T) tempArray[i++];
            } else if (i > mid) {
                arr[k] = (T) tempArray[j++];
            } else if (less(tempArray[j], tempArray[i])) {
                arr[k] = (T) tempArray[j++];
            } else {
                arr[k] = (T) tempArray[i++];
            }
        }
    }
}