package com.example.calculator.service;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CalculatorService {
    public BigDecimal calculate(BigDecimal firstNumber, BigDecimal secondNumber, String operator) {
        return switch (operator) {
            case "ADD" -> firstNumber.add(secondNumber);
            case "SUBTRACT" -> firstNumber.subtract(secondNumber);
            case "MULTIPLY" -> firstNumber.multiply(secondNumber);
            case "DIVIDE" -> divide(firstNumber, secondNumber);
            default -> throw new IllegalArgumentException("Unsupported operation selected.");
        };
    }

    public String symbolFor(String operator) {
        return switch (operator) {
            case "ADD" -> "+";
            case "SUBTRACT" -> "-";
            case "MULTIPLY" -> "*";
            case "DIVIDE" -> "/";
            default -> "?";
        };
    }

    private BigDecimal divide(BigDecimal firstNumber, BigDecimal secondNumber) {
        if (BigDecimal.ZERO.compareTo(secondNumber) == 0) {
            throw new IllegalArgumentException("Division by zero is not allowed.");
        }
        return firstNumber.divide(secondNumber, 10, RoundingMode.HALF_UP).stripTrailingZeros();
    }
}
