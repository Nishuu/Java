package com.company;

public class firstcode {
    public static void main(String[] args) {
        int[] marks = {21,12,9,3,4,5};
        System.out.println(marks[1]);
        for(int i=0; i< marks.length; i++){
            System.out.println(marks[i]);
        }
        //displaying array by for each loop(array transversal)
        for(int element:marks){
            System.out.println(element);
        }
        // Displaying 2D array using for loop
        int[][] flats= new int[2][3];
        flats[0][0]=101;
        flats[0][1]=102;
        flats[0][2]=103;
        flats[1][0]=201;
        flats[1][1]=202;
        flats[1][2]=203;

        for(int i=0;i< flats.length;i++){
            for(int j=0;j<flats[i].length;j++){
                System.out.print(flats[i][j]);
                System.out.print(" ");

            }
            System.out.println(" ");
        }


    }
}
