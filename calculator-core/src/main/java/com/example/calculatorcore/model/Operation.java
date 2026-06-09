package com.example.calculatorcore.model;

public class Operation {
    private String value;
    private OperationType type;

    public Operation(String value, OperationType type) {
        this.value = value;
        this.type = type;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public OperationType getType() {
        return type;
    }

    public void setType(OperationType type) {
        this.type = type;
    }

    // Удобный метод для проверок, является ли токен числом
    public boolean isNumber() {
        return this.type == OperationType.NUMBER;
    }

    @Override
    public String toString() {
        return value;
    }
}