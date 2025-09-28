package com.company;

class ThConstructor extends Thread{
    public ThConstructor(String name){
        super(name);
    }



    @Override
    public void run() {
        int i = 34;
        System.out.println("Good morning!");
        super.run();
    }
}
class ThConstructor2 implements Runnable{
    public ThConstructor2(Runnable r, String name){
        super();
    }

    @Override
    public void run() {
        int i = 45;
        System.out.println("Hello");
    }
}

public class Thread_Constructors {
    public static void main(String[] args) {
        ThConstructor t1= new ThConstructor("Nishuu");
        ThConstructor t2 = new ThConstructor("Ashi");

        t1.start();
        t2.start();

        System.out.println("The id of Thread t1 is : "+ t1.getId());
        System.out.println("The name of t1 is : "+ t1.getName());
        System.out.println("The id of Thread t2 is : "+ t2.getId());
        System.out.println("The name of t2 is : "+ t2.getName());


    }
}
