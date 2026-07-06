package com.example.calculator.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class CalculationRecord {
    private long id;
    private BigDecimal firstNumber;
    private BigDecimal secondNumber;
    private String operator;
    private BigDecimal result;
    private LocalDateTime createdAt;

    public CalculationRecord() {
    }

    public CalculationRecord(BigDecimal firstNumber, BigDecimal secondNumber, String operator, BigDecimal result) {
        this.firstNumber = firstNumber;
        this.secondNumber = secondNumber;
        this.operator = operator;
        this.result = result;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public BigDecimal getFirstNumber() {
        return firstNumber;
    }

    public void setFirstNumber(BigDecimal firstNumber) {
        this.firstNumber = firstNumber;
    }

    public BigDecimal getSecondNumber() {
        return secondNumber;
    }

    public void setSecondNumber(BigDecimal secondNumber) {
        this.secondNumber = secondNumber;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public BigDecimal getResult() {
        return result;
    }

    public void setResult(BigDecimal result) {
        this.result = result;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
