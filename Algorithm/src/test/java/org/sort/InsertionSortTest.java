package org.sort;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

class InsertionSortTest
{
    @Test
    void sort() {
        int[] arr = new int[]{5,9,11,2,1,3,8};
        InsertionSort.sort(arr);
        System.out.println(Arrays.toString(arr));
    }

}