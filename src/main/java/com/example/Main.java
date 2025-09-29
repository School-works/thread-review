package com.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int num = 10;
        Counter counter = new Counter(num);
        Counter secondCounter = new Counter(num);
        secondCounter.start();
        counter.start();
        try {
            counter.join();
            secondCounter.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name = scanner.nextLine();
        System.out.println("Hello, " + name + "!");
    }
}