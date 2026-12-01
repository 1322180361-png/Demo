package org.sort;

/*
冒泡排序
1.比较相邻的元素。如果前一个元素比后一个元素大，就交换这两个元素的位置。
2.对每一对相邻元素做同样的工作,从开始第一对元素到结尾的最后一对元素。最终最后位置的元素就是最大值。
 */
public class BubbleSort {

    public static void sort(Comparable[] arr) {
        for (int i = arr.length - 1; i > 0; i--) {
            for (int j = 0; j < i; j++) {
                if (greater(arr[j], arr[j + 1])) {
                    exchange(arr, j, j + 1);
                }
            }
        }

    }

    //判断V元素是否大于W元素
    public static boolean greater(Comparable V, Comparable W) {
        return V.compareTo(W) > 0;
    }

    public static void exchange(Comparable[] a, int i, int j) {
        Comparable temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }
}
