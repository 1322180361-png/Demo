package org.sort;

/*
排序原理
1.间隔 gap：把数组分成 gap 组，每组下标相差 gap
2.分组插入排序：每组内部执行插入排序，让局部有序
3.缩小间隔：gap = gap / 2，重复分组排序
4.终止条件：gap=1 时等价于普通插入排序，此时数组已接近有序，插入排序速度极快
 */
public class ShellSort {
    public static void sort(int[] arr) {
        //逐步推导排序
//        for (int gap = arr.length / 2; gap > 0; gap /= 2 ) {
//            for (int i = gap; i < arr.length; i++) {
//                for (int j = i; j >= gap; j -= gap) {
//                    if (arr[j] < arr[j - gap]) {
//                        temp = arr[j];
//                        arr[j] = arr[j - gap];
//                        arr[j - gap] = temp;
//                    }
//                }
//            }
//        }

        //2.移位进行排序
        for (int gap = arr.length / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < arr.length; i++) {
                int j = i;
                int temp = arr[j];
                if (arr[j] < arr[j - gap]) {
                    while (j - gap >= 0 && arr[j - gap] > temp) {
                        arr[j] = arr[j - gap];
                        j -= gap;
                    }
                    //.当退出循环后就给temp找到了插入的位置
                    arr[j] = temp;
                }
            }
        }
    }
}
