package org.sort;

/*
快速排序(Quicksort)是对冒泡排序的一种改进。基本思想是:通过一趟排序将要排序的数据分割成独立的两部分，
其中一部分的所有数据都比另外一部分的所有数据都要小，然后再按此方法对这两部分数据分别进行快速排序，
整个排序过程可以递归进行，以此达到整个数据变成有序序列
 */

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class QuickSort {

    /**
     * 快速排序入口递归方法
     * @param arr 待排序数组
     * @param left 左边界下标
     * @param right 右边界下标
     */
    public static void quickSort(int[] arr, int left, int right) {
        // 递归终止条件：区间只有一个元素或无元素
        if (left >= right) {
            return;
        }
        // 获取基准元素最终位置
        int pivotIndex = partition(arr, left, right);
        // 递归排序左区间 [left, pivotIndex-1]
        quickSort(arr, left, pivotIndex - 1);
        // 递归排序右区间 [pivotIndex+1, right]
        quickSort(arr, pivotIndex + 1, right);
    }

    /**
     * 分区函数：双指针法，返回基准值下标
     */
    private static int partition(int[] arr, int left, int right) {
        // 选最右侧元素作为基准
        int pivot = arr[right];
        // i 记录小于基准区域的右边界
        int i = left;

        // j 遍历 [left, right-1]
        for (int j = left; j < right; j++) {
            // 当前元素小于基准，交换到左区域
            if (arr[j] < pivot) {
                swap(arr, i, j);
                i++;
            }
        }
        // 将基准放到正确位置（i就是基准最终下标）
        swap(arr, i, right);
        return i;
    }

    // 交换数组两个下标元素
    private static void swap(int[] arr, int a, int b) {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }

}
