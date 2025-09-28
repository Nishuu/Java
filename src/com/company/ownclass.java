package com.company;

class Employeee{
    int id;
    String name;
    public void printDetails(){
        System.out.println("My id is "+ id);
        System.out.println("And my name is "+ name);

    }
}

public class ownclass {
    public static void main(String[] args) {
        System.out.println("This is our custom class");
        Employeee nishu = new Employeee();//Instanting a new employee object
        //Setting properties
        nishu.id=47;
        nishu.name="hataiya";
        System.out.println(nishu.id);
        nishu.printDetails();//  Printng attributes using method

    }
}
