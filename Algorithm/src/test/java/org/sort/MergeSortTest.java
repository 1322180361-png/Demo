package org.sort;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class MergeSortTest {
    @Test
    public void testMergeSort() {
        int[] arr = new int[] {1,-2,29,4,15,61,17,21,9,10};
        int[] temp = new int[arr.length];
        MergeSort.sort(arr, 0, arr.length - 1, temp);
        System.out.println(Arrays.toString(arr));
    }

}