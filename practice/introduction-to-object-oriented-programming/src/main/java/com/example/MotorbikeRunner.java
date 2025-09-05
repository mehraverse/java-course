package com.example;

public class MotorbikeRunner {
    public static void main(String[] args) {
        MotorBike ducati = new MotorBike(10);
        MotorBike honda = new MotorBike(20);
        MotorBike other = new MotorBike();

        other.start();
        ducati.start();
        honda.start();
    }
}
