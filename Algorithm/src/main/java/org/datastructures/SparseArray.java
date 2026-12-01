package org.datastructures;

import java.util.Arrays;

public class SparseArray {
    public static void main(String[] args) {
        // 创建一个原始的二维数组 11*11
        // 0表示没有棋子，1表示黑子 2表示白子
        int[][] chessArr = new int[11][11];
        chessArr[1][2] = 1;
        chessArr[2][3] = 2;

        int sum = 0;
        for (int[] ints : chessArr) {
            for (int j = 0; j < ints.length; j++) {
                if (ints[j] != 0) {
                    sum++;
                }
            }
        }
        int[][] sparseArr = new int[sum + 1][3];
        sparseArr[0][0] = 11;
        sparseArr[0][1] = 11;
        sparseArr[0][2] = sum;
        int a = 1;
        for (int i = 0; i < chessArr.length; i++) {
            for (int j = 0; j < chessArr[i].length; j++) {
                if (chessArr[i][j] != 0) {
                    sparseArr[a][0] = i;
                    sparseArr[a][1] = j;
                    sparseArr[a][2] = chessArr[i][j];
                    a++;
                }
            }
        }
        for (int i = 0; i < sparseArr.length; i++) {
            System.out.println(Arrays.toString(sparseArr[i]));
        }

    }
}
