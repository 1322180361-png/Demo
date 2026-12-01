package org.search;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InsertValueSearchTest {

    @Test
    void search() {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 10};
        List<Integer> search = InsertValueSearch.search(arr, 0, arr.length - 1, 10);
        System.out.println(search);
    }
}