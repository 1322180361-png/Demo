package org.tree;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class HeapSortTest {

    @Test
    void ascSort() {
        int[] arr = new int[]{4,6,8,5,9,-1,90,86};
        HeapSort.ascSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}