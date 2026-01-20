package ARRAY;

import java.util.Arrays;
import java.util.Scanner;

public class o1Basic {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a[] = new int[5];
      ;
        for(int i = 0; i < 5; i++) {
            System.out.print("Enter " + i +" element: ");
            a[i] = sc.nextInt();
        }
        int l = a.length;
        System.out.print("Your elements are: ");

        for(int i = 0; i <l ; i++) {

             if (i != l) {
                System.out.print(a[i] + ", ");
            } else {
                System.out.println(a[i]);
            }
        }
      }
    }

