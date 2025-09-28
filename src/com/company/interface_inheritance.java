package com.company;

interface sampleInterface{
    void meth1();
    void meth2();
}

interface ChildInterface extends sampleInterface{// interface inheritance
    void meth3();
    void meth4();
}

class Example implements ChildInterface{// we have to define methods of sampleInterface too!!
    @Override
    public void meth1() {
        System.out.println("Meth1");
    }

    @Override
    public void meth2() {
        System.out.println("meth2");
    }

    @Override
    public void meth3() {
        System.out.println("meth3");
    }

    @Override
    public void meth4() {
        System.out.println("meth4");
    }
}

public class interface_inheritance {
    public static void main(String[] args) {

    }
}
