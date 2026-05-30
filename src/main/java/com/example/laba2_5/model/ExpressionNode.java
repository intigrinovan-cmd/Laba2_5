package com.example.laba2_5.model;

public class ExpressionNode {
    private Operation operation;
    private ExpressionNode left;
    private ExpressionNode right;
    private boolean isUnary;

    public ExpressionNode(Operation operation) {
        this.operation = operation;
        this.isUnary = false;
    }

    public ExpressionNode(Operation operation, boolean isUnary) {
        this.operation = operation;
        this.isUnary = isUnary;
    }


    public Operation getToken() {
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
