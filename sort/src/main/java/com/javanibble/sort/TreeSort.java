package com.javanibble.sort;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.javanibble.sort.utils.BSTRecursiveGeneric;
import com.javanibble.sort.utils.SortAlgorithm;

/**
 * Implementation of the Tree Sort algorithm.
 *
 * <p>This algorithm was taken from the
 * <a href="https://github.com/TheAlgorithms/Java">TheAlgorithms/Java</a> repository.
 * See the original <a href="https://github.com/TheAlgorithms/Java/blob/master/src/main/java/com/thealgorithms/sorts/TreeSort.java">TreeSort</a> class.
 */
public class TreeSort implements SortAlgorithm {

    @Override
    public <T extends Comparable<T>> T[] sort(T[] unsortedArray) {
        return doTreeSortArray(unsortedArray);
    }

    @Override
    public <T extends Comparable<T>> List<T> sort(List<T> unsortedList) {
        return doTreeSortList(unsortedList);
    }

    private <T extends Comparable<T>> T[] doTreeSortArray(T[] unsortedArray) {
        // sort through the list path and copy the result back into the initial array
        List<T> sortedList = doTreeSortList(Arrays.asList(unsortedArray));
        return sortedList.toArray(unsortedArray);
    }

    private <T extends Comparable<T>> List<T> doTreeSortList(Iterable<T> unsortedList) {
        // the BST ignores duplicate keys, so pair every element with its position to keep equal values apart
        BSTRecursiveGeneric<Keyed<T>> tree = new BSTRecursiveGeneric<>();

        // add all elements to the tree
        int position = 0;
        for (T element : unsortedList) {
            tree.add(new Keyed<>(element, position++));
        }

        // get the sorted list by inorder traversal of the tree and return it
        List<T> sortedList = new ArrayList<>();
        for (Keyed<T> keyed : tree.inorderSort()) {
            sortedList.add(keyed.value());
        }
        return sortedList;
    }

    /**
     * An element plus its original position. Equal elements are ordered by position,
     * which also makes the sort stable.
     */
    private record Keyed<T extends Comparable<T>>(T value, int position) implements Comparable<Keyed<T>> {
        @Override
        public int compareTo(Keyed<T> other) {
            int byValue = value.compareTo(other.value);
            return byValue != 0 ? byValue : Integer.compare(position, other.position);
        }
    }
}
