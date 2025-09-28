package com.company;

class MyThPriorities extends Thread{
    public MyThPriorities (String name){
        super(name);
    }

    @Override
    public void run() {
        System.out.println("Thankyou"+ this.getName());
    }
}

public class Thread_priorities {
    public static void main(String[] args) {

        MyThPriorities m1= new MyThPriorities("Nishu 1");
        MyThPriorities m2= new MyThPriorities("Nishu 2");
        MyThPriorities m3= new MyThPriorities("Nishu 3");
        MyThPriorities m4= new MyThPriorities("Nishu 4");
        MyThPriorities m5= new MyThPriorities("Nishu 5");

        System.out.println(m4.getPriority());
        m4.setPriority(Thread.MAX_PRIORITY);

        m1.start();
        m2.start();
        m3.start();
        m4.start();
        m5.start();
    }
}
