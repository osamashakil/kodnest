package ARRAY;

import java.util.Scanner;

public class o3_2DArray {
    public static void main(String[] args) {
        int a[][] = new int[3][5];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an elements: ");
        for(int i= 0; i<a.length; i++){   // for rows
            for(int j=0; j< a[i].length; j++){   // taking each rows element
                a[i][j] = sc.nextInt();

            }

        }

        System.out.println("Elements are: ");
        for(int i = 0; i < a.length; i++) {   // printing  rows element
            for(int j = 0; j < a[i].length; j++) {       // printing each element of rows 
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }
}
