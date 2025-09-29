package com.example;

public class Counter extends Thread {

    int a;

    public Counter(int a) {
        this.a = a;
    }


    public void run() {
        for (int i = 1; i <= a; i++) {
            System.out.println(Thread.currentThread().getName());
           /*  try {
                Thread.sleep(1000); // Pause for 1 second
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }*/
        }
        System.out.println("DONE");
    }

    
}
