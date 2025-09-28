package com.company;

import java.util.*;

public class Arraylist_java {
    public static void main(String[] args) {

        ArrayList <Integer> l1 = new ArrayList<>();
        ArrayList <Integer> l2 = new ArrayList<>(5);//Creates an empty list with initial capacity 5
        l2.add(12);
        l2.add(16);
        l2.add(18);

        l1.add(4);
        l1.add(9);
        l1.add(5);
        l1.add(8);
        l1.add(0,2);//phle 0th index pr 2 add hoga fr 7 ho jaega aur 2 1st index pr chala jaega
        l1.add(0,7);
        l1.addAll(l2);//All the elements of l2 will get add up in l1
        // l1.clear(); will clear all the elements in l1
        System.out.println(l1.contains(8));
        System.out.println(l1.indexOf(8));// If we enters a value which is not inside the list then it will return -1
        l1.set(1,34);// will set 34 at index 1 and remove the previous value

        for(int i=0; i<l1.size();i++){
            System.out.println(l1.get(i));
        }

    }
}
