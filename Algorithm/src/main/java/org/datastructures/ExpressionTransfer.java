package org.datastructures;

import java.util.*;

public class ExpressionTransfer {

    /* S1 符号栈;S2 数栈
    1、从头开始逐个遍历中缀表达式的每一个 token（数字、运算符、左括号、右括号）
    2、如果当前字符是操作数（数字），直接添加到S2
    3、如果当前字符是 ** 左括号 ( **，直接压入S1
    4、如果当前字符是右括号 )：
    循环弹出S1栈顶元素，追加至S2；直到碰到栈顶为左括号。将左括号弹出栈、丢弃，不加入S2。
    5、如果当前是普通运算符，比较符号优先级：
        5.1、如果S1为空，或者栈顶元素为左括号"(",则直接将此运算符入栈
        5.2、否则，若当前元素比栈顶元素符号优先级高，也将运算符放入S1
        5.3、否则，将S1栈顶的运算符弹出并放入S2中，再次转到5.1与S1中新的栈顶元素进行比较
    6、遍历完整个表达式所有字符
    7、将S1剩余的运算符放入S2中
    8、循环把栈内剩下全部运算符依次弹出，最终得到的字符串逆序便是后缀表达式
     */
    public static String infixToPostfix(String infix) {
        List<String> infixStringList = tokenize(infix);
        // 运算符栈，推荐ArrayDeque替代Stack
        Deque<String> opStack = new ArrayDeque<>();
        // 直接保存后缀结果，不要第二个栈！
        StringBuilder result = new StringBuilder();

        for (String s : infixStringList) {
            // 数字
            if (s.matches("\\d+")) {
                result.append(s).append(" "); //空格分隔token，避免粘连
            } else if ("(".equals(s)) {
                opStack.push(s);
            } else if (")".equals(s)) {
                // 防护：栈不为空并且没遇到左括号
                while (!opStack.isEmpty() && !"(".equals(opStack.peek())) {
                    result.append(opStack.pop()).append(" ");
                }
                // 弹出左括号，丢弃
                if (!opStack.isEmpty()) {
                    opStack.pop();
                }
            } else {
                // 当前运算符优先级 <=栈顶，弹出
                while (!opStack.isEmpty()
                        && !"(".equals(opStack.peek())
                        && Operation.getValue(s) <= Operation.getValue(opStack.peek())) {
                    result.append(opStack.pop()).append(" ");
                }
                opStack.push(s);
            }
        }
        // 剩余运算符全部出栈
        while (!opStack.isEmpty()) {
            result.append(opStack.pop()).append(" ");
        }
        // 去掉末尾多余空格
        return result.toString().trim();
    }

    /**
     * 手动指针拆分表达式token：数字、运算符、括号
     *
     * @param expr 原始中缀表达式，例："12+34*(56-7)"
     * @return 分词列表
     */
    public static List<String> tokenize(String expr) {
        List<String> tokenList = new ArrayList<>();
        // 去除全部空格
        expr = expr.replaceAll(" ", "");
        int index = 0;
        int len = expr.length();

        while (index < len) {
            char ch = expr.charAt(index);

            // 1. 当前字符是运算符或者括号，直接作为token
            if (ch == '+' || ch == '-' || ch == '*' || ch == '/'
                    || ch == '(' || ch == ')') {
                tokenList.add(String.valueOf(ch));
                index++;
            }
            // 2. 读取连续多位数字
            else if (Character.isDigit(ch)) {
                StringBuilder numSb = new StringBuilder();
                // 往后循环读取所有连续数字
                while (index < len && Character.isDigit(expr.charAt(index))) {
                    numSb.append(expr.charAt(index));
                    index++;
                }
                tokenList.add(numSb.toString());
            } else {
                // 非法字符
                throw new RuntimeException("表达式含有非法字符：" + ch);
            }
        }
        return tokenList;
    }
}


class Operation {
    private static final Integer ADD = 1;
    private static final Integer SUB = 1;
    private static final Integer MULTI = 2;
    private static final Integer DIV = 2;

    public static Integer getValue(String op) {
        return switch (op) {
            case "+" -> ADD;
            case "-" -> SUB;
            case "*" -> MULTI;
            case "/" -> DIV;
            default -> throw new RuntimeException("不合法");
        };
    }
}
