package org.sort;

/*
1.尽可能的一组数据拆分成两个元素相等的子组，并对每一个子组继续拆分,直到拆分后的每个子组的元素个数是1为止。
2.将相邻的两个子组进行合并成一个有序的大组;
3.不断的重复步骤2，直到最终只有一个组为止。
 */
public class MergeSort {


    public static void sort(int[] arr, int left, int right, int[] temp) {
        if (left < right) {
            int mid = (left + right) / 2;
            //向左递归分解
            sort(arr, left, mid, temp);
            //向右递归分解
            sort(arr, mid + 1, right, temp);
            merge(arr, left, mid, right, temp);
        }
    }

    /**
     * 合并到方法
     *
     * @param arr   排序的原始数组
     * @param left  左边有序序列的初始索引
     * @param mid   中间索引
     * @param right 右边索引
     * @param temp  做中转的数组
     */
    public static void merge(int[] arr, int left, int mid, int right, int[] temp) {
        int i = left;// 初始化 i,左边有序序列的初始索引
        int j = mid + 1;// 初始化 j,右边有序序列的初始索引
        int t = 0;// 指向 temp 数组的当前索引
        // 1 先把左右两边的数组按照规则填充到temp数组，直到左右两边的数组有一边处理完为止
        while (i <= mid && j <= right) {
            // 如果左边的有序序列的当前元素小于右边有序序列的当前元素，则将左边的当前元素拷贝到temp数组
            if (arr[i] <= arr[j]) {
                temp[t] = arr[i];
                i++;
                t++;
            } else {// 反之 将右边的当前元素拷贝到temp数组
                temp[t] = arr[j];
                j++;
                t++;
            }
        }
        // 2 把有剩余元素的一边的剩余数据全部填充到temp
        while (i <= mid) { //左边的有序序列还有剩余元素，就全部填充到temp数组
            temp[t] = arr[i];
            i++;
            t++;

        }
        while (j <= right) { //右边的有序序列还有剩余元素，就全部填充到temp数组
            temp[t] = arr[j];
            j++;
            t++;

        }
        // 3 将temp数组的元素拷贝到arr数组
        // 注意并不是每次都拷贝所有元素
        t = 0;
        int tempLeft = left;
        while (tempLeft <= right) {
            arr[tempLeft] = temp[t];
            tempLeft++;
            t++;
        }
    }

}
