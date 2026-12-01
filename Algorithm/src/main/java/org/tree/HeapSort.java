package org.tree;

public class HeapSort {


    /**
     * 将数组升序排序，大顶堆
     *
     * @param arr:需要排序的数组
     */
    public static void ascSort(int[] arr) {
        //非叶子节点子树调整大顶堆
        for (int i = arr.length / 2 - 1; i >= 0; i--) {
            adjustBigHeap(arr, i, arr.length);
        }

        //将堆顶元素和末尾元素交换，将最大元素"沉"到数组末端
        //重新调整结构，使其满足堆定义，然后继续交换堆顶元素与当前末尾元素，反复执行调整+交换步，直到整个序列有序
        int temp;
        for (int j = arr.length - 1; j > 0; j--) {
            temp = arr[j];
            arr[j] = arr[0];
            arr[0] = temp;
            adjustBigHeap(arr, 0, j);
        }
    }

    /**
     * 将一个数组(二叉树)调整成大顶堆
     * 完成以i对应的非叶子节点的树调整成大顶堆
     *
     * @param arr:待调整的数组
     * @param i:表示非叶子节点在数组中索引
     * @param length:表示对多少个元素继续调整，length是在逐渐减少
     */
    public static void adjustBigHeap(int[] arr, int i, int length) {
        int temp = arr[i];
        // k = i * 2 + 1 即为 i节点的左子节点
        for (int k = i * 2 + 1; k < length; k = k * 2 + 1) {
            if (k + 1 < length && arr[k] < arr[k + 1]) {//说明左子节点的数小于右子节点
                k++;// k 指向右子节点
            }
            if (arr[k] > temp) {
                arr[i] = arr[k];//把较大的值赋给当前节点
                i = k;// i 指向 k，继续循环比较
            } else {
                break;
            }
        }
        // 当for循环结束后，已经将以i为父节点的树的最大值放在了顶部
        arr[i] = temp;// 将 temp 放在调整后的位置

    }
}
