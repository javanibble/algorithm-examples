package com.javanibble.sort;

import java.util.PriorityQueue;

/**
 * Implementation of the Priority Queue Sort algorithm for integer arrays, using a min-heap.
 *
 * <p>This algorithm was taken from the
 * <a href="https://github.com/TheAlgorithms/Java">TheAlgorithms/Java</a> repository.
 * See the original <a href="https://github.com/TheAlgorithms/Java/blob/master/src/main/java/com/thealgorithms/sorts/PriorityQueueSort.java">PriorityQueueSort</a> class.
 */
public final class PriorityQueueSort {

    // Private constructor to prevent instantiation (utility class)
    private PriorityQueueSort() {
    }

    /**
     * Sorts the given array in ascending order using a PriorityQueue.
     *
     * @param arr the array to be sorted
     * @return the sorted array (in-place)
     */
    public static int[] sort(int[] arr) {
        if (arr == null || arr.length == 0) {
            return arr;
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int num : arr) {
            pq.offer(num);
        }

        int i = 0;
        while (!pq.isEmpty()) {
            arr[i++] = pq.poll();
        }

        return arr;
    }
}
