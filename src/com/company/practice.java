package com.company;

class Employee{
    int salary;
    String name;

    public int getSalary(){
        return salary;
    }
    public String getName(){
        return name;
    }
    public void setName(String n){
        name= n;
    }
}

public class practice {
    public static void main(String[] args) {
        Employee nishu= new Employee();
        nishu.salary=33;
        nishu.name="Hataiya";
        nishu.setName("Ashi");
        System.out.println(nishu.getName());
    }
}
