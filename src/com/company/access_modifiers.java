package com.company;

class MyEmployee{
    private int id;
    private String name;

    public MyEmployee(){
        id = 123;
        name= "Please input name";
    }
    public MyEmployee(String n){// Constructor overloading
        name= n;
    }

    public void setId(int i){
        id=i;
    }
    public int getId(){
        return id;
    }
    public void setName(String n){
        this.name=n;
    }
    public String getName(){
        return name;
    }

}

public class access_modifiers {
    public static void main(String[] args) {
        MyEmployee kapil= new MyEmployee();
        kapil.setName("Garhakota");
        kapil.setId(11);
        System.out.println(kapil.getName());
        MyEmployee aagam= new MyEmployee();
        System.out.println(aagam.getName());//Constructor invoked automatically
        MyEmployee muskan=new MyEmployee("Muskan kapil");
        System.out.println(muskan.getName());
    }
}
