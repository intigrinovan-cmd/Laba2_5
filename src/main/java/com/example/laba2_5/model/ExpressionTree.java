package com.example.laba2_5.model;

import java.util.*;

public class ExpressionTree {
    private ExpressionNode root;
    private final List<Operation> operations;
    private boolean isValid;

    public ExpressionTree(String expression) {
        this.operations = new ArrayList<>();
        this.isValid = checkValid(expression);
    }

    private boolean checkValid(String expression) {
        try {
            List<Operation> operationList = splitOperation(expression);
            operations.addAll(operationList);
            if (operationList.isEmpty()) return false;

            List<Operation> postfix = infixToPostfix(operationList);
            root = buildTree(postfix);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private List<Operation> splitOperation(String expression) {
        List<Operation> operations = new ArrayList<>();
        char[] chars = expression.replaceAll("\\s+", "").toCharArray();

        for (int i = 0; i < chars.length; i++) {
            char c = chars[i];

            if (Character.isDigit(c) || c == '.') {
                StringBuilder sb = new StringBuilder();
                boolean hasDecimal = false;
                boolean hasDigit = false;

                while (i < chars.length && (Character.isDigit(chars[i]) || chars[i] == '.')) {
                    if (chars[i] == '.') {
                        if (hasDecimal) return new ArrayList<>();
                        hasDecimal = true;
                    } else {
                        hasDigit = true;
                    }
                    sb.append(chars[i]);
                    i++;
                }
                i--;

                String numberStr = sb.toString();
                if (!hasDigit || numberStr.endsWith(".") || numberStr.equals(".")) {
                    return new ArrayList<>();
                }

                try {
                    double value = Double.parseDouble(numberStr);
                    operations.add(new Operation(value));
                } catch (NumberFormatException e) {
                    return new ArrayList<>();
                }
            } else if (c == '+') {
                operations.add(new Operation(OperationType.ADD));
            } else if (c == '-') {
                boolean isUnary = false;
                if (operations.isEmpty()) {
                    isUnary = true;
                } else {
                    OperationType lastType = operations.get(operations.size() - 1).getType();
                    if (lastType == OperationType.LEFT_PAREN ||
                            lastType == OperationType.ADD ||
                            lastType == OperationType.SUBTRACT ||
                            lastType == OperationType.MULTIPLY ||
                            lastType == OperationType.POWER ||
                            lastType == OperationType.ROOT) {
                        isUnary = true;
                    }
                }
                if (isUnary) {
                    operations.add(new Operation(OperationType.UNARY_MINUS));
                } else {
                    operations.add(new Operation(OperationType.SUBTRACT));
                }
            } else if (c == '*' || c == '×') {
                operations.add(new Operation(OperationType.MULTIPLY));
            } else if (c == '^') {
                operations.add(new Operation(OperationType.POWER));
            } else if (c == '√') {
                operations.add(new Operation(OperationType.ROOT));
            } else if (c == '(') {
                operations.add(new Operation(OperationType.LEFT_PAREN));
            } else if (c == ')') {
                operations.add(new Operation(OperationType.RIGHT_PAREN));
            }
        }
        return operations;
    }

    private List<Operation> infixToPostfix(List<Operation> operations) {
        List<Operation> output = new ArrayList<>();
        Stack<Operation> operators = new Stack<>();

        for (Operation operation : operations) {
            switch (operation.getType()) {
                case NUMBER:
                    output.add(operation);
                    break;
                case UNARY_MINUS:
                case ROOT:
                    operators.push(operation);
                    break;
                case ADD:
                case SUBTRACT:
                case MULTIPLY:
                case POWER:
                    while (!operators.isEmpty() &&
                            getPrecedence(operators.peek()) >= getPrecedence(operation) &&
                            !operators.peek().getType().equals(OperationType.LEFT_PAREN)) {
                        output.add(operators.pop());
                    }
                    operators.push(operation);
                    break;
                case LEFT_PAREN:
                    operators.push(operation);
                    break;
                case RIGHT_PAREN:
                    while (!operators.isEmpty() &&
                            !operators.peek().getType().equals(OperationType.LEFT_PAREN)) {
                        output.add(operators.pop());
                    }
                    if (!operators.isEmpty()) operators.pop();
                    break;
            }
        }
        while (!operators.isEmpty()) {
            output.add(operators.pop());
        }
        return output;
    }

    private int getPrecedence(Operation operation) {
        return switch (operation.getType()) {
            case POWER -> 4;
            case UNARY_MINUS, ROOT -> 3;
            case MULTIPLY -> 2;
            case ADD, SUBTRACT -> 1;
            default -> 0;
        };
    }

    private ExpressionNode buildTree(List<Operation> postfix) {
        Stack<ExpressionNode> stack = new Stack<>();

        for (Operation operation : postfix) {
            if (operation.getType() == OperationType.NUMBER) {
                stack.push(new ExpressionNode(operation));
            } else if (operation.getType() == OperationType.UNARY_MINUS || operation.getType() == OperationType.ROOT) {
                ExpressionNode node = new ExpressionNode(operation, true);
                if (!stack.isEmpty()) node.setLeft(stack.pop());
                stack.push(node);
            } else {
                ExpressionNode node = new ExpressionNode(operation);
                if (!stack.isEmpty()) node.setRight(stack.pop());
                if (!stack.isEmpty()) node.setLeft(stack.pop());
                stack.push(node);
            }
        }
        return stack.isEmpty() ? null : stack.pop();
    }

    public double evaluate() {
        if (!isValid || root == null) {
            throw new IllegalStateException("Invalid expression");
        }
        return evaluateNode(root);
    }

    private double evaluateNode(ExpressionNode node) {
        if (node == null) return 0;

        if (node.isLeaf() && node.getToken().getType() == OperationType.NUMBER) {
            return node.getToken().getValue();
        }

        if (node.isUnary()) {
            double val = evaluateNode(node.getLeft());
            return switch (node.getToken().getType()) {
                case UNARY_MINUS -> -val;
                case ROOT -> {
                    if (val < 0) throw new ArithmeticException("Root of negative number");
                    yield Math.sqrt(val);
                }
                default -> 0;
            };
        }

        double left = evaluateNode(node.getLeft());
        double right = evaluateNode(node.getRight());

        return switch (node.getToken().getType()) {
            case ADD -> left + right;
            case SUBTRACT -> left - right;
            case MULTIPLY -> left * right;
            case POWER -> Math.pow(left, right);
            default -> 0;
        };
    }

    public boolean isValid() {
        return isValid;
    }

    @Override
    public String toString() {
        if (root == null) return "";
        return toString(root);
    }

    private String toString(ExpressionNode node) {
        if (node == null) return "";
        if (node.isLeaf()) return node.getToken().toString();
        if (node.isUnary()) {
            String op = node.getToken().getType() == OperationType.ROOT ? "√" : "-";
            return op + toString(node.getLeft());
        }
        return "(" + toString(node.getLeft()) + " " + node.getToken().getType().getSymbol() + " " + toString(node.getRight()) + ")";
    }
}