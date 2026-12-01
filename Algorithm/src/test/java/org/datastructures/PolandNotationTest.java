package org.datastructures;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PolandNotationTest {

    @Test
    void cal() {
        int cal = PolandNotation.cal("30 4 + 5 * 6 -");
        System.out.println(cal);
        System.out.println(PolandNotation.cal("5 4 * 8 - 60 + 8 2 / +"));;
    }
}