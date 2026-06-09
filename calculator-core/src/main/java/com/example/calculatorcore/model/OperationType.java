package com.example.calculatorcore.model;

public enum OperationType {
    NUMBER,
    ADD("+"),
    SUBTRACT("-"),
    MULTIPLY("*"),
    POWER("^"),
    ROOT("√"),
    LEFT_PAREN("("),
    RIGHT_PAREN(")"),
    UNARY_MINUS("u-");

    private final String symbol;

    OperationType() {
        this.symbol = "";
    }
    OperationType(String symbol) {
        this.symbol = symbol;
    }


    public String getSymbol() {
        return symbol;
    }
}
