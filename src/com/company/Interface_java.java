package com.company;

interface cycle{
    int a = 23; // we can also define property in interface
    void applyBreak(int decrement);
    void speedUp(int increment);
    private void cyclistGreet(){    //we cannot run it directly
        System.out.println("Hey cyclist!!");
    }
    default void runnigCycle(){
        cyclistGreet();
        System.out.println("Cycle is running!");// Default methods
    }
}

interface Horncycle{
    void blowHornNagin();
    void blowHornFlute();
}

class AvonCycle implements cycle{
    @Override
    public void applyBreak(int decrement) {
        System.out.println("Applying break");
    }

    @Override
    public void speedUp(int increment) {
        System.out.println("Speeding up");
    }
}
class ModifiedCycle implements cycle,Horncycle{// We can implement more than one interface in single clss
    @Override
    public void speedUp(int increment) {
        System.out.println("Speeding up!");
    }

    @Override
    public void applyBreak(int decrement) {
        System.out.println("Applying Break!");
    }

    @Override
    public void blowHornFlute() {
        System.out.println("Playing Flute Sound");
    }

    @Override
    public void blowHornNagin() {
        System.out.println("Playing Nagin Sound");
    }
}

public class Interface_java {
    public static void main(String[] args) {
        AvonCycle nishucycle=new AvonCycle();
        nishucycle.applyBreak(12);
        System.out.println(nishucycle.a);
        // We cannot modify the properties of interface as they are final
        //nishucycle.a= 34;----> error
        
        //Private method accessed by using other method within a interface
        nishucycle.runnigCycle();
        //nishucycle.cyclistGreet();----> Throws an error

        // POLYMORPHISM USING INTERFACE
        cycle cy= new ModifiedCycle();
        cy.applyBreak(21);// Tis is ModifiedCycle but use it as cycle
        //cy.blowHornNagin();---> error
    }
}
