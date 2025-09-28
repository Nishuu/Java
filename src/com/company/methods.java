package com.company;

public class methods {
    static void sayHello(){
        System.out.println("Hello");
    }
    static void changeArray(int[] arr){
        arr[0]=98;
    }
    static int logic(int a, int b ){//a and b are parameters
        int c;
        if(a>b){
            c=a+b;
        }
        else{
            c=(a+b)*5;
        }
        //a=99; no change will be there on calling method even if we changes values of a and b
        return c;
    }
    public static void main(String[] args) {
        int x=12;
        int y=5;
        int z= logic(x,y);//x and y are arguments-arguments are actual
        System.out.println(z);
        //Array can be changed using methods!!
        int[] marks={45,65,78,98,77};
        changeArray(marks);
        System.out.println(marks[0]);

    }
}
