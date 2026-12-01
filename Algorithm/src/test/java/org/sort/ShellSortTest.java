package org.sort;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class ShellSortTest
{
    @Test
    void sortTest() {
        int[] arr = new int[] {1,2,23,14,5,16,71,8,99};
        ShellSort.sort(arr);
        System.out.println(Arrays.toString(arr));
    }

}