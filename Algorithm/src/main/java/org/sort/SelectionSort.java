package org.sort;

/*
排序原理
1.每一次遍历的过程中，都假定第一个索引处的元素是最小值,和其他索引处的值依次进行比较，如果当前索引处的值大于其他某个索引处的值，
则假定其他某个索引出的值为最小值，最后可以找到最小值所在的索引
2.交换第一个索引处和最小值所在的索引处的值
 */
public class SelectionSort {
    public static void sort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    min = j;
                }
            }
            if (min != i) {
                exchange(arr, i, min);
            }
        }

    }

    public static void exchange(int[] arr, int a, int b) {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }
}
