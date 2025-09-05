package com.example;

public class BiNumber {
    private int firstNumber;
    private int secondNumber;

    BiNumber(int firstNumber, int secondNumber) {
        this.firstNumber = firstNumber;
        this.secondNumber = secondNumber;
    }

    public int add() {
        return firstNumber + secondNumber;
    }

    public int multiply() {
        return firstNumber * secondNumber;
    }

    public void doubleIt() {
        this.firstNumber = 2 * this.firstNumber;
        this.secondNumber = 2 * this.secondNumber;
        System.out.println("Numbers doubled");
    }

    public int getFirstNumber() {
        return firstNumber;
    }

    public int getSecondNumber() {
        return secondNumber;
    }
}
