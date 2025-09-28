package com.company;

class MyRunnable1 implements Runnable{

    @Override
    public void run() {// We have to override run() method---> karna hi padega
        int i = 0;
        while (i < 4000) {
            System.out.println("My Thread 1 is running");
            i++;
        }
    }
}
class MyRunnable2 implements Runnable{

    @Override
    public void run() {
        int i = 0;
        while (i < 4000) {
            System.out.println("Running Thread 2");
            i++;
        }
    }
}

public class Runnable_java {
    public static void main(String[] args) {
        MyRunnable1 bullet1 = new MyRunnable1();
        Thread gun1 = new Thread(bullet1);

        MyRunnable2 bullet2 = new MyRunnable2();
        Thread gun2 = new Thread(bullet2);

        gun1.start();
        gun2.start();
    }
}
