package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    void testAdd() {
        assertEquals(5, calculator.add(2, 3));
        assertEquals(0, calculator.add(-2, 2));
        assertEquals(-6, calculator.add(-3, -3));
    }

    @Test
    void testSubtract() {
        assertEquals(1, calculator.subtract(4, 3));
        assertEquals(-4, calculator.subtract(-2, 2));
        assertEquals(0, calculator.subtract(-3, -3));
    }

    @Test
    void testMultiply() {
        assertEquals(12, calculator.multiply(3, 4));
        assertEquals(-4, calculator.multiply(-2, 2));
        assertEquals(9, calculator.multiply(-3, -3));
    }

    @Test
    void testDivide() {
        assertEquals(2, calculator.divide(6, 3));
        assertEquals(-2, calculator.divide(-4, 2));
        assertEquals(3, calculator.divide(9, 3));
    }

    @Test
    void testDivideByZero() {
        assertThrows(ArithmeticException.class, () -> calculator.divide(10, 0));
    }
    @Test
    void testisPalindrome() {
        assertTrue(calculator.isPalindrome("malayalam"));
        assertFalse(calculator.isPalindrome("Race"));
    }
}

