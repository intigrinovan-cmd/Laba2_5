package com.lab2_5;

import com.example.laba2_5.model.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ExpressionTreeTest {

    @Test
    public void testAllOperations() {
        // Тесты сложения
        assertEquals(5, new ExpressionTree("2+3").evaluate(), 0.0001);
        assertEquals(10, new ExpressionTree("5+5").evaluate(), 0.0001);

        // Тесты вычитания
        assertEquals(6, new ExpressionTree("10-4").evaluate(), 0.0001);
        assertEquals(-2, new ExpressionTree("3-5").evaluate(), 0.0001);

        // Тесты умножения
        assertEquals(12, new ExpressionTree("3*4").evaluate(), 0.0001);
        assertEquals(0, new ExpressionTree("0*5").evaluate(), 0.0001);

        // Тесты степени
        assertEquals(8, new ExpressionTree("2^3").evaluate(), 0.0001);
        assertEquals(1, new ExpressionTree("5^0").evaluate(), 0.0001);

        // Тесты корня
        assertEquals(3, new ExpressionTree("2√9").evaluate(), 0.0001);
        assertEquals(2, new ExpressionTree("3√8").evaluate(), 0.0001);
    }

    @Test
    public void testComplexExpressions() {
        assertEquals(14, new ExpressionTree("2+3*4").evaluate(), 0.0001);
        assertEquals(20, new ExpressionTree("(2+3)*4").evaluate(), 0.0001);
        assertEquals(-2, new ExpressionTree("-5+3").evaluate(), 0.0001);
        assertEquals(2, new ExpressionTree("5+-3").evaluate(), 0.0001);
        assertEquals(6.2, new ExpressionTree("2.5+3.7").evaluate(), 0.0001);
    }

    @Test
    public void testEdgeCases() {
        // Просто число
        assertEquals(42, new ExpressionTree("42").evaluate(), 0.0001);

        // Отрицательное число
        assertEquals(-42, new ExpressionTree("-42").evaluate(), 0.0001);

        // Двойной унарный минус
        assertEquals(5, new ExpressionTree("-(-5)").evaluate(), 0.0001);

        // С пробелами
        assertEquals(5, new ExpressionTree(" 2 + 3 ").evaluate(), 0.0001);
        assertEquals(14, new ExpressionTree("2   +   3   *   4").evaluate(), 0.0001);
    }

    @Test
    public void testPrecedence() {
        assertEquals(7, new ExpressionTree("1+2*3").evaluate(), 0.0001);
        assertEquals(9, new ExpressionTree("(1+2)*3").evaluate(), 0.0001);
        assertEquals(5, new ExpressionTree("2^2+1").evaluate(), 0.0001);
        assertEquals(8, new ExpressionTree("(2^2)*2").evaluate(), 0.0001);
    }

    @Test
    public void testUnaryMinusPrecedence() {
        assertEquals(-4, new ExpressionTree("-2^2").evaluate(), 0.0001);
        assertEquals(4, new ExpressionTree("(-2)^2").evaluate(), 0.0001);
    }

    @Test
    public void testDecimalNumbers() {
        assertEquals(0.3, new ExpressionTree("0.1+0.2").evaluate(), 0.0001);
        assertEquals(0.4, new ExpressionTree(".4").evaluate(), 0.0001);

        ExpressionTree tree1 = new ExpressionTree("1..2");
        assertFalse(tree1.isValid());
        assertThrows(IllegalStateException.class, () -> tree1.evaluate());

        ExpressionTree tree2 = new ExpressionTree("1.1.1");
        assertFalse(tree2.isValid());
        assertThrows(IllegalStateException.class, () -> tree2.evaluate());

        ExpressionTree tree3 = new ExpressionTree("1.");
        assertFalse(tree3.isValid());
        assertThrows(IllegalStateException.class, () -> tree3.evaluate());

        ExpressionTree tree4 = new ExpressionTree(".");
        assertFalse(tree4.isValid());
        assertThrows(IllegalStateException.class, () -> tree4.evaluate());
    }
}
