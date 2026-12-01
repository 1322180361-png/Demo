package org.kmp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KMPTest {

    @Test
    void violenceMatch() {
        String str1 = "acf,ser,peedd";
        String str2 = "pee";
        System.out.printf(String.valueOf(KMP.violenceMatch(str1, str2)));
    }
}