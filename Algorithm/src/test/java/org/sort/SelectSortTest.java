package org.sort;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

class SelectSortTest {
    @Test
    void selectSort() {
        int[] arr = new int[]{5, 4, 3, 2, 1};
        SelectionSort.sort(arr);
        System.out.println(Arrays.toString(arr));
    }

}