package tech.work.demo;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private static Calculator calculator;

    @BeforeAll
    static void init() {
        CalculatorTest.calculator = new Calculator();
    }

    @Test
    void whenAddTwoIntegersThenGetRightInteger() {
        var result = calculator.add(10, 4);
        assertEquals(14, result);
    }

    @Test
    void whenAddTwoIntegersThenCantGetWrongInteger() {
        var result = calculator.add(10, 4);
        assertNotEquals(15, result);
    }

    @Test
    void whenSubtractTwoIntegersThenGetRightInteger() {
        var result = calculator.sub(10, 4);
        assertEquals(6, result);
    }

    @Test
    void whenSubtractTwoIntegersThenCantGetWrongInteger() {
        var result = calculator.sub(10, 4);
        assertNotEquals(7, result);
    }

    @Test
    void whenMultiplyTwoIntegersThenGetRightInteger() {
        var result = calculator.mul(10, 4);
        assertEquals(40, result);
    }

    @Test
    void whenMultiplyTwoIntegersThenCantGetWrongInteger() {
        var result = calculator.mul(10, 4);
        assertNotEquals(41, result);
    }

    @Test
    void whenDivideTwoIntegersThenGetRightFloat() {
        var result = calculator.div(10, 4);
        assertEquals(2.5, result, 0.1);
    }

    @Test
    void whenDivideTwoIntegersThenCantGetWrongFloat() {
        var result = calculator.div(10, 4);
        assertNotEquals(2.9, result, 0.1);
    }

    @Test
    void whenDivideToZeroThenGetArithmeticException() {
        assertThrowsExactly(ArithmeticException.class, () -> calculator.div(10, 0));
    }

}