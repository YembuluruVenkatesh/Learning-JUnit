package com.example.JUnit;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    Calculator calculator = new Calculator();

    @Test
    void testAddition() {
        assertEquals(30, calculator.add(10,20));
    }

    @Test
    void testNotEquals() {
        assertNotEquals(100, calculator.add(10,20));
    }

    @Test
    void testEvenNumber() {
        assertTrue(calculator.isEven(100));
    }

    @Test
    void testOddNumber() {
        assertFalse(calculator.isEven(99));
    }

    @Test
    void testNull() {
        assertNull(calculator.getNullValue());
    }

    @Test
    void testNotNull() {
        assertNotNull(calculator.getName());
    }

    @Test
    void testSameObject() {
        Calculator c1 = calculator;
        Calculator c2 = calculator;
        assertSame(c1,c2);
    }

    @Test
    void testNotSameObject() {
        Calculator c1 = new Calculator();
        Calculator c2 = new Calculator();
        assertNotSame(c1,c2);
    }

    @Test
    void testArray() {
        int[] expected = {10,20,30};
        assertArrayEquals(expected, calculator.getNumbers());
    }

}