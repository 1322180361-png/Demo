package org.search;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BinarySearchTest {

    @Test
    void search() {
        int[] array = new int[]{-2,1,69,100,100,100,100,101,200,200,201};
        List<Integer> search = BinarySearch.searchAll(array, 0, array.length - 1, 100);
        System.out.println(search);
    }
}