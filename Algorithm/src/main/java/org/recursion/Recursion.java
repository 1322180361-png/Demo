package org.recursion;

public class Recursion {
    public static void main(String[] args) {
        test(4);
    }

    private static void test(int n) {
        if (n > 2) {
            test(n - 1);
        }
        System.out.println(n);
    }

    private static int factorial(int n) {
        if (n < 2) {
            return 1;
        }
        return n * factorial(n - 1);
    }
}
