package com.company;//com is a package and company is subpackage
//There can be many different subpackages inside same package as : com.nishu,com.ashi etc

class checking{
    public int x = 2;
    protected int y= 5;
    int z= 6;
    private int p= 9;
    public void meth1(){
        // All can be accessed within same class
        System.out.println(x);
        System.out.println(y);
        System.out.println(z);
        System.out.println(p);
    }
}

public class Packages_and_accessModifier {
    public static void main(String[] args) {
        checking c = new checking();
        c.meth1();
        System.out.println(c.x);
        System.out.println(c.y);
        System.out.println(c.z);
        //System.out.println(c.p); ----> private cannot be accessed within same package

    }
}
