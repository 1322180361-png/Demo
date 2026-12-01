package org.datastructures;
// 用数组模拟栈

import java.util.*;

public class ArrayStack {
    private int maxSize;
    private int[] stack;
    private int top;

    public ArrayStack(int maxSize) {
        this.maxSize = maxSize;
        stack = new int[maxSize];
        top = -1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == maxSize - 1;
    }

    /**
     * 向栈里添加元素
     *
     * @param value: 需要添加的元素
     * @return: 是否添加成功
     */
    public boolean push(int value) {
        if (isFull()) {
            return false;
        }
        top++;
        stack[top] = value;
        return true;
    }

    /**
     * 从栈里取出元素
     *
     * @return: 取出的元素值
     */
    public int pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        return stack[top--];
    }


    /**
     * 查看栈顶元素，但不取出
     *
     * @return
     */
    public int peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        return stack[top];
    }

    /**
     * 遍历栈，从栈顶开始显示数据
     *
     * @return: 栈中所有数据
     */
    public List<Integer> allValues() {
        List<Integer> result = new ArrayList<>();
        if (isEmpty()) {
            return result;
        }
        for (int i = top; i >= 0; i--) {
            result.add(stack[i]);
        }
        return result;
    }


    //使用栈完成表达式的计算
    /*
     1.通过一个index 值(索引)，来遍历我们的表达式
     2.如果我们发现是一个数字,就直接入数栈
     3.如果发现扫描到是一个符号,就分如下情况
     3.1 如果发现当前的符号栈为空，就直接入栈
     3.2 如果符号栈有操作符，就进行比较,如果当前的操作符的优先级小于或者等于栈中的操作符，就需要从数栈中pop出两个数,
     在从符号栈中pop出一个符号，进行运算，将得到结果，入数栈，然后将当前的操作符入号栈；
     如果当前的操作符的优先级大于栈中的操作符，就直接入符号栈.
     4.当表达式扫描完毕，就顺序的从数栈和符号栈中pop出相应的数和符号，并运算
     5.最后在数栈只有一个数字，就是表达式的结果
     */
    Set<Character> highLevel = Set.of('*', '/');
    Set<Character> lowLevel = Set.of('+', '-');

    public double calculator(String expression) {
        char[] chars = expression.toCharArray();
        ArrayStack numberStack = new ArrayStack(chars.length / 2 + 1);
        ArrayStack operationStack = new ArrayStack(chars.length / 2 + 1);
        for (int i = 0; i < chars.length; i++) {
            char c = chars[i];
            if (!isOperation(c)) {
                numberStack.push(chars[i] - 48);
            } else if (operationStack.isEmpty() || highLevel.contains(c)) {
                operationStack.push(c);
            } else if (lowLevel.contains(c) && !operationStack.isEmpty() && highLevel.contains((char) operationStack.peek())) {
                numberStack.push(cal(numberStack.pop(), numberStack.pop(), (char) operationStack.pop()));
                operationStack.push(c);
            } else {
                operationStack.push(c);
            }
        }

        while (!operationStack.isEmpty()) {
            numberStack.push(cal(numberStack.pop(), numberStack.pop(), (char) operationStack.pop()));
        }
        return numberStack.pop();

    }

    public int cal(int num1, int num2, char operator) {
        int res = 0;
        switch (operator) {
            case '*':
                res = num1 * num2;
                break;
            case '/':
                res = num2 / num1;
                break;
            case '+':
                res = num1 + num2;
                break;
            case '-':
                res = num2 - num1;
                break;
            default:
        }
        return res;
    }

    public boolean isOperation(char val) {
        return highLevel.contains(val) || lowLevel.contains(val);
    }

    /**
     * 判断给定字符串中，括号是否成对出现
     *
     * @param expression：需要判断的字符串
     * @return: 结果
     */
    public static boolean bracketMatch(String expression) {
        ArrayDeque<Character> stack = new ArrayDeque<>();
        char[] chars = expression.toCharArray();
        for (char c : chars) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (stack.isEmpty()) {
                    return false;
                }
                Character pop = stack.pop();
                if (!isMatch(pop, c)) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    /**
     * 判断左右括号是否配对
     */
    private static boolean isMatch(char left, char right) {
        return (left == '(' && right == ')')
                || (left == '[' && right == ']')
                || (left == '{' && right == '}');
    }


}
