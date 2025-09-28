package com.company;

import java.util.*;

public class Linked_list {
    public static void main(String[] args) {

        LinkedList <Integer> l1 = new LinkedList<>();
        LinkedList <Integer> l2 = new LinkedList<>();//Creates an empty list with initial capacity 5
        l2.add(12);
        l2.add(16);
        l2.add(18);

        l1.add(4);
        l1.add(9);
        l1.add(5);
        l1.add(8);
        l1.addLast(89);
        l1.add(0,2);
        l1.add(0,7);
        l1.addAll(l2);//All the elements of l2 will get add up in l1
        // l1.clear(); will clear all the elements in l1

        for(int i=0; i<l1.size();i++){
            System.out.println(l1.get(i));
        }
    }
}
