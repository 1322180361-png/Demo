package org.datastructures;

import java.util.*;

public class PolandNotation {

    public static int cal(String suffixExpression) {

        String[] split = suffixExpression.split(" ");
        List<String> strings = new ArrayList<>(List.of(split));
        Stack<String> stack = new Stack<>();
        for (String string : strings) {
            if (string.matches("\\d+")) {
                stack.push(string);
            } else {
                int num2 = Integer.parseInt(stack.pop());
                int num1 = Integer.parseInt(stack.pop());
                int result = cal(num1, num2, string);
                stack.push(String.valueOf(result));
            }
        }
        return Integer.parseInt(stack.pop());
    }

    public static int cal(int num1, int num2, String operator) {
        int res = 0;
        switch (operator) {
            case "*":
                res = num1 * num2;
                break;
            case "/":
                res = num1 / num2;
                break;
            case "+":
                res = num1 + num2;
                break;
            case "-":
                res = num1 - num2;
                break;
            default:
        }
        return res;
    }
}
class Solution {
    public int removeElement(int[] nums, int val) {
        int[] result = new int[nums.length];
        int p0 = 0;
        int valNum = 0;
        for (int num : nums) {
            if (num != val) {
                result[p0++] = num;
            }else {
                valNum++;
            }
        }
        nums = result;
        return nums.length - valNum;
    }
}