package com.company;

class Animal{
    public int legs;

    public int getLegs(){
        return legs;
    }

    public void setLegs(int l){
        this.legs= l;
    }
    String sound;
    String food;

    public Animal(){
        System.out.println("I am a constructor");
    }

    public Animal(int x){
        System.out.println("I am base constructor with value of x : "+x);
    }
    public void meth1(){
        System.out.println("I am method of class Animal!");
    }
    public void ani1(){
        System.out.println("Welcome to Animal world");
    }
}
class Dog extends Animal{
    int horns;

    public Dog(){
        System.out.println("I am a derived class constructor");
    }

    public Dog(int x, int y ){
        super(x);
        System.out.println("I am derived constructor with value of y : "+y);
    }
    public void meth1(){
        System.out.println("I am method of class Dog!");// Method overriding
    }
    public void dogs(){
        System.out.println("Welcome to Dog world");
    }
}

public class inheritance {
    public static void main(String[] args) {
        Dog tommy= new Dog();
        tommy.sound="Barking";
        System.out.println(tommy.sound);
        tommy.setLegs(4);
        System.out.println(tommy.getLegs());
        Dog sheru= new Dog();
        Dog kalu= new Dog(11,23);

        Animal buffalo= new Animal();
        buffalo.meth1();
        tommy.meth1();

        Animal puppy= new Dog();// Allowed (Runtime polymorphism)
      //  Dog kutta= new Animal();---> Not allowed

        puppy.meth1();
        puppy.ani1();  // Allowed ----- dynamic method dispatch
        //puppy.dogs();----> Not allowed




    }
}
