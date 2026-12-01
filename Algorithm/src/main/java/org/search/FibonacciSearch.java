//package org.search;
//
//import java.util.Arrays;
//
//public class FibonacciSearch {
//
//
//    public static int[] fib(int n) {
//        if (n <= 0) {
//            return new int[0];
//        }
//        int[] result = new int[n];
//        result[0] = 1;
//        result[1] = 1;
//        for (int i = 2; i < n; i++) {
//            result[i] = result[i - 1] + result[i - 1];
//        }
//        return result;
//    }
//
//    public static int search(int[] array, int value) {
//        if (array == null || array.length == 0) return -1;
//        if (array.length == 1) return array[0];
//        int left = 0;
//        int right = array.length - 1;
//        int k = 0; //斐波那契分割数值的下标
//        int mid;
//        int[] fib = fib(20);
//        while (right > fib[k] - 1) {
//            k++;
//        }
//        int[] temp = Arrays.copyOf(array, fib[k]);
//        for (int i = right + 1; i <= temp.length; i++) {
//            temp[i] = array[right];
//        }
//
//        while (left < right) {
//            mid = left + fib[k - 1] - 1;
//            if (value < temp[mid]) {
//                right = mid - 1;
//                k--;
//            } else if (value > temp[mid]) {
//                left = mid + 1;
//                k -= 2;
//            }
//        }
//    }
//}
