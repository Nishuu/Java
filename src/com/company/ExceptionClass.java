package com.company;

import java.util.Scanner;

class MyException2 extends Exception{
    @Override
    public String toString() {
        return "I am a toString()";
    }

    @Override
    public String getMessage() {
        return "I am getMessage()";
    }
}
class NegativeRadiusException extends Exception{
    @Override
    public String toString() {
        return "Please input a valid Radius";
    }

    @Override
    public String getMessage() {
        return "Negative exception error!";
    }
}

public class ExceptionClass {
    public static int divide(int a, int b) throws ArithmeticException{ // We mention that it may throw Arithmetic Exception
        // => We have to handle This Arithmetic Exception in main method
        int c = a/b;
        return c;
    }

    public static double area ( double r ) throws NegativeRadiusException{
        if (r<0){
            throw new NegativeRadiusException();
        }
        double result = Math.PI*r*r;
        return result;
    }
    public static int division2 (){
        try{
            int a= 12;
            int b=0;
            int c= a/b;
            return c;
        }
        catch (Exception e){
            System.out.println("Exception");
        }
        finally {// If we don't use finally keyword then Cleaning up resources will not run
            System.out.println("Cleaning up resources... End of the function!");
        }
        return -1;

    }


    public static void main(String[] args) {
        int a= 1;
        if (a<9){
            try{
                throw new MyException2();
            }
            catch (Exception e){
                System.out.println(e.getMessage());
                System.out.println(e.toString());
                System.out.println(e);
            }
        }

        //Throw and Throws keyword
        try {
            int e = divide(12,0);
            System.out.println(e);
        }
        catch (Exception e){
            System.out.println("Exception Occured !!");
        }

        // Usage of finally keyword
        int x= division2();




        }
    }

