package com.company;

public class Try_Catch {
    public static void main(String[] args) {
        int a = 6000;
        int b = 0;

        try{
            int c = a/b;
            System.out.println("the result is : "+c);
        } catch (Exception e) {
            System.out.println("Can't run due to ");
            System.out.println(e);
        }



    }
}
