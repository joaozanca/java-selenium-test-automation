package com.company;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class BasicMathTests {

    @Test 
    void addition() {
        int number1 = 1;
        int number2 = 1;
        
        int actual = number1 + number2; // No vídeo ela usa uma classe calculadora, você pode fazer direto assim para testar
        int expected = 2;
        
        Assertions.assertEquals(expected, actual);
    }
}