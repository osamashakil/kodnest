package ARRAY;

import java.util.Scanner;

public class o4_JaggedArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[][] = new int[3][];
        arr[0] = new int[5];
        arr[1] = new int[2];
        System.out.println("Enter elements: ");

        
        for(int i = 0; i < arr.length-1; i++) {
            for(int j = 0; j <= arr[i].length-1; j++) {
                arr[i][j] = sc.nextInt();
            }
            System.out.println();
        }

        System.out.println("Your elements are: ");
        for(int i = 0; i < arr.length-1; i++) {
            for(int j = 0; j <= arr[i].length-1; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }


}
