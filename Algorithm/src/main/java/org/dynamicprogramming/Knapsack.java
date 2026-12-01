package org.dynamicprogramming;

//动态规划解决背包问题
public class Knapsack {

    public static void main(String[] args) {
        int[] weight = {1,3,4};
        int[] value  = {15,20,30};
        int bagSize = 4;
        int n = weight.length;

        int[][] dp = new int[n+1][bagSize+1];
        // i从1~n：前i件物品
        for(int i = 1; i <= n; i++){
            int w = weight[i-1];
            int v = value[i-1];
            for(int j = 1; j <= bagSize; j++){
                if(j < w){
                    // 放不下，只能不选
                    dp[i][j] = dp[i-1][j];
                }else{
                    // 选 or 不选，取最大值
                    dp[i][j] = Math.max(dp[i-1][j], dp[i-1][j - w] + v);
                }
            }
        }
        System.out.println(dp[n][bagSize]); // 输出最大价值
    }
}
