package org.datastructures;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExpressionTransferTest {
    @Test
    public void testInfixToPostfix() {
        String expression = "1+(5-3)*5-8";
        String postfix = ExpressionTransfer.infixToPostfix(expression);
        System.out.println(postfix);
    }

}