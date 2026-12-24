package com.example.JUnit_Test_Suites_Mockito;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class CalculatorTest {
    Calculator calculator=new Calculator();
    @Test
    void testAddition(){
        int result=calculator.add(10,20);
        assertEquals(30,result);

    }
    @Test
    void testSubtract() {

    int result=calculator.substract(20,5);
    assertEquals(15,result);

    }

    @Test
    void testmultiply() {

        int result=calculator.multiply(21,7);
        assertEquals(147,result);
    }

    @Test
    void testDivision() {

       int result=calculator.division(45,3);
      assertEquals(15,result);

    }

    @Test
    void testTrue() {assertTrue(10 > 5);
    }

    @Test
    void testFalse() {
        assertFalse(10 < 5);
    }
    @Test
            void testThrow() {
        assertThrows(
                ArithmeticException.class, () -> calculator.division(10, 0)
        );
    }
}
