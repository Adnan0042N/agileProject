package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Method;
import java.util.Arrays;

public class AppTest {

    // Embedded calculator logic
    public static double calculate(double num1, double num2, char op) {
        switch (op) {
            case '+':
                return num1 + num2;
            case '-':
                return num1 - num2;
            case '*':
                return num1 * num2;
            case '/':
                if (num2 == 0)
                    throw new IllegalArgumentException("Division by zero!");
                return num1 / num2;
            default:
                throw new IllegalArgumentException("Invalid operator!");
        }
    }

    @Test
    void testAddition() {
        assertEquals(5.0, calculate(2.0, 3.0, '+'), 0.001);
    }

    @Test
    void testSubtraction() {
        assertEquals(-1.0, calculate(2.0, 3.0, '-'), 0.001);
    }

    @Test
    void testMultiplication() {
        assertEquals(6.0, calculate(2.0, 3.0, '*'), 0.001);
    }

    @Test
    void testDivision() {
        assertEquals(2.0, calculate(6.0, 3.0, '/'), 0.001);
    }

    @Test
    void testDivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> calculate(5.0, 0.0, '/'));
    }

    @Test
    void testInvalidOperator() {
        assertThrows(IllegalArgumentException.class, () -> calculate(5.0, 3.0, '?'));
    }

    // Run tests from main (JUnit reflection runner)
    public static void main(String[] args) throws Exception {
        Class<?> testClass = AppTest.class;
        Method[] methods = testClass.getDeclaredMethods();
        int passed = 0, failed = 0;

        for (Method m : methods) {
            if (m.isAnnotationPresent(Test.class)) {
                try {
                    m.invoke(null);
                    System.out.println("PASS: " + m.getName());
                    passed++;
                } catch (Throwable t) {
                    System.out.println("FAIL: " + m.getName() + " - " + t.getCause().getMessage());
                    failed++;
                }
            }
        }
        System.out.printf("Tests: %d passed, %d failed%n", passed, failed);
    }
}
