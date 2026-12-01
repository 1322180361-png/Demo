package org.datastructures;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class ArrayStackTest {
    @Test
    void push() {
        ArrayStack arrayStack = new ArrayStack(10);
        arrayStack.push(1);
        arrayStack.push(2);
        arrayStack.push(3);
        System.out.println(arrayStack.pop());
        System.out.println(arrayStack.allValues());
    }

    @Test
    void calculator(){
        ArrayStack arrayStack = new ArrayStack(10);
        double calculator = arrayStack.calculator("3+2*6-2");
        System.out.println(calculator);
    }

    @Test
    void testBracketMatch(){
        System.out.println(ArrayStack.bracketMatch("(2)(342))"));
    }

}