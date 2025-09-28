package com.company;

class Mythread1 extends Thread{

    @Override
    public void run() {
        int i = 0;
        while (i < 4000) {
            System.out.println("My cooking Thread is running");
            System.out.println("I am happy");
            i++;
        }
    }
}
class Mythread2 extends Thread{
    int i = 0;
    @Override
    public void run() {
        int i = 0;
        while (i < 4000) {
            System.out.println("My Thread is chatting with her");
            System.out.println("I am Sad");
            i++;
        }
    }
}


public class Threads_inJava {
    public static void main(String[] args) {
        Mythread1 m1 = new Mythread1();
        Mythread2 m2 = new Mythread2();
        m1.start();// sometimes m1 will and sometimes m2 at same time
        m2.start();

        Mythread1 m3 = new Mythread1();
        Mythread2 m4 = new Mythread2();
        m3.start();

        //If we want m3 to run first and complete its execution --> we use join()
        try {
            m3.join();
        }
        catch (Exception e){
            System.out.println(e);
        }

        m4.start();

    }
}
