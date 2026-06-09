package com.example.calculatorcore.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ExpressionTreeTest {

    @Test
    public void testAddition() {
        ExpressionTree tree = new ExpressionTree("2+3");
        assertTrue(tree.isValid());
        assertEquals(5.0, tree.evaluate(), 0.0001);
    }

    @Test
    public void testPriority() {
        ExpressionTree tree = new ExpressionTree("2+2*2");
        assertEquals(6.0, tree.evaluate(), 0.0001);
    }

    @Test
    public void testParentheses() {
        ExpressionTree tree = new ExpressionTree("(2+3)*4");
        assertEquals(20.0, tree.evaluate(), 0.0001);
    }

    @Test
    public void testInvalidExpression() {
        ExpressionTree tree = new ExpressionTree("2++3*");
        assertFalse(tree.isValid(), "Выражение с лишними знаками должно помечаться как невалидное");
    }

    @Test
    public void testEmptyExpression() {
        ExpressionTree tree = new ExpressionTree("");
        assertFalse(tree.isValid(), "Пустая строка не должна быть валидным выражением");
    }

    @Test
    public void testNegativeNumbers() {
        ExpressionTree tree = new ExpressionTree("-5+3");
        assertEquals(-2.0, tree.evaluate(), 0.0001);
    }
}
