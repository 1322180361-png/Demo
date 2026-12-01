package org.search;

import java.util.ArrayList;
import java.util.List;

public class BinarySearch {
    //

    /**
     * 二分查找要求数组必须是有序的,此方法只能找到一个索引。如果一个数组中有相同的元素，则只能找到一个
     *
     * @param array:原始数组
     * @param left:左边起始位置索引
     * @param right:右边终止位置索引
     * @param value:需要查找的值
     * @return: 所在位置
     */
    public static int search(int[] array, int left, int right, int value) {
        int mid = (left + right) / 2;
        int midValue = array[mid];
        if (left > right) {
            return -1;
        }
        if (midValue == value) {
            return mid;
        } else if (midValue > value) {
            return search(array, left, mid - 1, value);
        } else {
            return search(array, mid + 1, right, value);
        }

    }

    /**
     * 二分查找要求数组必须是有序的,此方法能找到所有元素
     * 处理:在找到一个元素位置后，不要立刻返回，分别向mid的左右两边扫描，找到所有符合的元素索引
     *
     * @param array:原始数组
     * @param left:左边起始位置索引
     * @param right:右边终止位置索引
     * @param value:需要查找的值
     * @return: 元素所在位置
     *
     */
    public static List<Integer> searchAll(int[] array, int left, int right, int value) {
        List<Integer> locations = new ArrayList<>();
        if (left > right) {
            return locations;
        }
        // 防止(left+right)溢出
        int mid = left + (right - left) / 2;
        int midValue = array[mid];

        if (midValue == value) {
            // 向左扫描所有相同元素
            int temp = mid;
            while (temp - 1 >= left && array[temp - 1] == value) {
                temp--;
            }
            // temp现在是最左边的目标下标
            // 从左往右全部加入，保证升序
            while (temp <= right && array[temp] == value) {
                locations.add(temp);
                temp++;
            }
            return locations;
        } else if (midValue > value) {
            // 向左递归
            return searchAll(array, left, mid - 1, value);
        } else {
            // 向右递归
            return searchAll(array, mid + 1, right, value);
        }
    }
}
