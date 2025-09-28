package com.company;

public class varArgs {
    static int sum(int...arr){  //No parameter is necessary
       int result=0;
       for(int a: arr){  //Read as for a in arr
           result+= a;
       }
       return result;
    }
    static int sum2(int b , int...arr){  //b is necessary parameter
        int result2=b;
        for(int x:arr){
            result2+=x;
        }
        return result2;

    }
    public static void main(String[] args) {
        System.out.println("Sum of 2,6,9 is : "+ sum(2,6,9));
        System.out.println("Sum of nothing is :  " + sum());
        System.out.println(sum2(2,3,5,7));
    }
}
