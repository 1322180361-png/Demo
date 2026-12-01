package org.sort;


import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class BubbleSortTest {
    @Test
    public void sortTest() {
        Integer[] arr = {1,4,6,2,3,9,8};
        BubbleSort.sort(arr);
        System.out.println(Arrays.toString(arr));
    }

}