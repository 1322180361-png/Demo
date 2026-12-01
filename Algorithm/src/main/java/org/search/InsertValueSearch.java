package org.search;

import java.util.ArrayList;
import java.util.List;

public class InsertValueSearch {
    public static List<Integer> search(int[] array, int left, int right, int value) {
        List<Integer> result = new ArrayList<>();
        //array[0] > value || array[array.length - 1] < value 这句判断必须有，否则可能造成mid越界
        if (left > right || array[0] > value || array[array.length - 1] < value) {
            return result;
        }
        int mid = left + (right - left) * (value - array[left]) / (array[right] - array[left]);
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
                result.add(temp);
                temp++;
            }
            return result;
        } else if (midValue > value) {
            return search(array, left, mid - 1, value);
        } else {
            return search(array, mid + 1, right, value);
        }

    }
}
