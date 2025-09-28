package com.company;

abstract class Parent2{
    void Parent2(){
        System.out.println("I am a constructor of parent class");
    }
    abstract public void greet();
    abstract public void welcome();
}
class Child2 extends Parent2{//we have to implement all abstract methods
    @Override
    public void greet() {
        System.out.println("Good morning!");
    }

    @Override
    public void welcome() {
        System.out.println("Welcome!");
    }
}
abstract class Child3 extends Parent2{  //if we don't write abstract we can't create new method sayHello
    public void sayHello(){
        System.out.println("Hello!");
    }
}

public class AbstractAndInterface {
    public static void main(String[] args) {

        Parent2 p= new Parent2() {
            @Override
            public void greet() {

            }

            @Override
            public void welcome() {

            }
        };
        //Parent2 pa= new Parent2(); ---> Create error because abstract class cannot be instantiated
        Child2 c = new Child2(); //Child class ka object bna skte h
        //Child3 c3= new Child3(); ----> Error because Child3 is also a abstract class
        Parent2 p4= new Child2();
        p4.greet();
    }
}
