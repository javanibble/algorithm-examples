package com.javanibble.sort;

import com.javanibble.sort.utils.SortAlgorithm;
import com.javanibble.sort.utils.SortUtils;

/**
 * Implementation of the Swap Sort algorithm.
 *
 * <p>This algorithm was taken from the
 * <a href="https://github.com/TheAlgorithms/Java">TheAlgorithms/Java</a> repository.
 * See the original <a href="https://github.com/TheAlgorithms/Java/blob/master/src/main/java/com/thealgorithms/sorts/SwapSort.java">SwapSort</a> class.
 */
public class SwapSort implements SortAlgorithm {

    @Override
    public <T extends Comparable<T>> T[] sort(T[] array) {
        int index = 0;

        while (index < array.length - 1) {
            final int amountSmallerElements = this.getSmallerElementCount(array, index);

            if (amountSmallerElements > 0) {
                int target = index + amountSmallerElements;
                // Skip slots that already hold an equal element, otherwise two equal values swap forever
                while (array[target].compareTo(array[index]) == 0) {
                    target++;
                }
                SortUtils.swap(array, index, target);
            } else {
                index++;
            }
        }

        return array;
    }

    private <T extends Comparable<T>> int getSmallerElementCount(final T[] array, final int index) {
        int counter = 0;
        for (int i = index + 1; i < array.length; i++) {
            if (SortUtils.less(array[i], array[index])) {
                counter++;
            }
        }

        return counter;
    }
}
