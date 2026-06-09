package com.example.calculatorcore.model;

public class ExpressionNode {
    private ExpressionTree.Operation operation;
    private ExpressionNode left;
    private ExpressionNode right;
    private boolean isUnary;

    public ExpressionNode(ExpressionTree.Operation operation) {
        this.operation = operation;
        this.isUnary = false;
    }

    public ExpressionNode(ExpressionTree.Operation operation, boolean isUnary) {
        this.operation = operation;
        this.isUnary = isUnary;
    }

    public double evaluateNode() {
        if (isLeaf() && operation.getType() == OperationType.NUMBER) {
            return operation.getValue();
        }

        if (isUnary) {
            double val = left.evaluateNode();
            return switch (operation.getType()) {
                case UNARY_MINUS -> -val;
                case ROOT -> {
                    if (val < 0) throw new ArithmeticException("Root of negative number");
                    yield Math.sqrt(val);
                }
                default -> 0;
            };
        }

        double leftVal = left.evaluateNode();
        double rightVal = right.evaluateNode();

        return switch (operation.getType()) {
            case ADD -> leftVal + rightVal;
            case SUBTRACT -> leftVal - rightVal;
            case MULTIPLY -> leftVal * rightVal;
            case POWER -> Math.pow(leftVal, rightVal);
            default -> 0;
        };
    }

    public ExpressionTree.Operation getToken() {
        return operation;
    }

    public ExpressionNode getLeft() {
        return left;
    }

    public void setLeft(ExpressionNode left) {
        this.left = left;
    }

    public ExpressionNode getRight() {
        return right;
    }

    public void setRight(ExpressionNode right) {
        this.right = right;
    }

    public boolean isUnary() {
        return isUnary;
    }

    public boolean isLeaf() {
        return left == null && right == null;
    }
}