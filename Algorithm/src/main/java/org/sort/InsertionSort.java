package org.sort;

/*
1.把所有的元素分为两组，已经排序的和未排序的;
2.找到未排序的组中的第一个元素，向已经排序的组中进行插入;
3,倒叙遍历已经排序的元素，依次和待插入的元素进行比较，直到找到一个元素小于等于待插入元素，那么就把待插入元素放到这个位置，其他的元素向后移动一位;
 */
public class InsertionSort {
    public static void sort(int[] args) {
        for (int i = 1; i < args.length; i++) {
            for (int j = i; j > 0; j--) {
                if (args[j - 1] > args[j]) {
                    int temp = args[j - 1];
                    args[j - 1] = args[j];
                    args[j] = temp;
                } else {
                    break;
                }
            }
        }
    }

}
