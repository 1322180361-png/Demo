package org.kmp;

public class KMP {

    // 暴力匹配解决字符串匹配问题
    public static int violenceMatch(String str1, String str2) {
        char[] str1CharArray = str1.toCharArray();
        char[] str2CharArray = str2.toCharArray();
        int s1Length = str1.length();
        int s2Length = str2.length();
        int i = 0;
        int j = 0;
        while (i < s1Length && j < s2Length) {
            if (str1CharArray[i] == str2CharArray[j]) {
                i++;
                j++;
            } else {
                i = i - j + 1;
                j = 0;
            }
        }
        if (j == s2Length) {
            return i - j;
        } else {
            return -1;
        }
    }

    //先得到部分匹配表再进行匹配
    public static int kmp(String str1, String str2){
        int[] partedMatch = partMatch(str2);
        for (int i = 0,j = 0;i < str1.length();i++){
            while (j > 0 && str1.charAt(i) != str2.charAt(j)){
                j = partedMatch[j - 1];
            }
            if (str1.charAt(i) == str2.charAt(j)){
                j++;
            }
            if (j == str2.length()){
                return i - j + 1;
            }
        }
        return -1;

    }

    // 获取部分匹配表
    public static int[] partMatch(String str){
        int length = str.length();
        int[] result = new int[length];
        result[0] = 0;
        for (int i = 1,j = 0;i < length;i++){
            while (j > 0 && str.charAt(i) != str.charAt(j)){
                j = result[j - 1];
            }
            if (str.charAt(i) == str.charAt(j)){
                j++;
            }
            result[i] = j;
        }
        return result;
    }
}
