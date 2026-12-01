package org.sort;

public class QuickSort2 {
    public void sort(int[] arr,int left,int right) {
        int l = left; //左下标
        int r = right; //右下标
        int pivot = arr[(left + right) / 2]; // 中轴值
        int temp;
        // while循环的目的是让比pivot小的值放在左边，比pivot大的值放在右边
        while (l <= r) {
            // 在pivot的左边一直找，找到大于等于pivot值才退出
            while (arr[l] < pivot) {
                l+=1;
            }
            // 在pivot的右边一直找，找到小于等于pivot值才退出
            while (arr[r] > pivot) {
                r-=1;
            }
            // 如果l>=r;说明pivot的左边已经全部小于pivot，右边全部大于pivot
            if(l >= r){
                break;
            }
            // 交换
            temp = arr[l];
            arr[l] = arr[r];
            arr[r] = temp;

            // 交换后如果左指针位置刚好是基准，右指针左移一位；
            //如果右指针位置刚好是基准，左指针右移一位；
            //避免基准元素重复参与交换、卡死循环。
            if (arr[l] == pivot) {
                r-=1;
            }
            // 如果交换完后,arr[r] == pivot，则l++ 后移
            if (arr[r] == pivot) {
                l+=1;
            }
        }
        //一轮分区结束后，若两指针停在同一个下标，手动错开指针：l 右移、r 左移。
        //目的是防止递归时区间边界不变，造成无限递归、栈溢出。
        if (l == r){
            l += 1;
            r -=1;
        }
        //向左递归
        if (left < r){
            sort(arr,left,r);
        }
        //向右递归
        if (right > l){
            sort(arr,l,right);
        }

    }
}
