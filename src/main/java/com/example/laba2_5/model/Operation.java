package com.example.laba2_5.model;

public class Operation {
    private final OperationType type;
    private final double value;
    private final String stringValue;

    public Operation(OperationType type) {
        this.type = type;
        this.value = 0;
        this.stringValue = type.getSymbol();
    }
    public Operation(double value) {
        this.type = OperationType.NUMBER;
        this.value = value;
        this.stringValue = String.valueOf(value);
    }


    public OperationType getType() {
        return type;
    }
    public double getValue() {
        return value;
    }

    @Override
    public String toString() {
        return type == OperationType.NUMBER ?
                String.valueOf(value) : type.getSymbol();
    }
}
