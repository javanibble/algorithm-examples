package com.javanibble.sort;

import com.javanibble.sort.utils.SortAlgorithm;
import com.javanibble.sort.utils.SortUtils;

/**
 * Implementation of the Gnome Sort algorithm.
 *
 * <p>This algorithm was taken from the
 * <a href="https://github.com/TheAlgorithms/Java">TheAlgorithms/Java</a> repository.
 * See the original <a href="https://github.com/TheAlgorithms/Java/blob/master/src/main/java/com/thealgorithms/sorts/GnomeSort.java">GnomeSort</a> class.
 */
public class GnomeSort implements SortAlgorithm {

    @Override
    public <T extends Comparable<T>> T[] sort(final T[] array) {
        int i = 1;
        int j = 2;
        while (i < array.length) {
            if (SortUtils.less(array[i - 1], array[i])) {
                i = j++;
            } else {
                SortUtils.swap(array, i - 1, i);
                if (--i == 0) {
                    i = j++;
                }
            }
        }

        return array;
    }
}
