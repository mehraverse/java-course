package com.example.multithreading;

class Task1 extends Thread {
    @Override
    public void run() {
        System.out.println("Task 1 KICKOFF");
        for (int i = 101; i <= 200; i++) {
            System.out.print(i);
        }
        System.out.println();
        System.out.println("Task 1 Done");
    }
}

class Task2 implements Runnable {
    @Override
    public void run() {
        System.out.println("Task 2 KICKOFF");
        for (int i = 201; i <= 300; i++) {
            System.out.print(i);
        }
        System.out.println();
        System.out.println("Task 2 Done");
    }
}

class Task3 implements Runnable {
    @Override
    public void run() {
        System.out.println("Task 3 KICKOFF");
        for (int i = 301; i <= 400; i++) {
            System.out.print(i);
        }
        System.out.println();
        System.out.println("Task 3 Done");
    }
}

public class ThreadsBasicRunner {
    public static void main(String[] args) throws InterruptedException {
        // task1
        Task1 taskFirst = new Task1();
        taskFirst.start();
        Thread threadForSecond = new Thread(new Task2());
        threadForSecond.start();
        taskFirst.join();
        Thread threadForThird = new Thread(new Task3());
        threadForThird.start();
    }
}
