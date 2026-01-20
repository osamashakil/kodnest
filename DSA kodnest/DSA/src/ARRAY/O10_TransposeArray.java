package ARRAY;

import java.util.Scanner;

public class O10_TransposeArray
{
    public static void main(String[] args) {
        int arr[][] = new  int[2][3];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter elements: ");

        for(int i = 0; i < arr.length; i ++) {
            for(int j = 0; j < arr[i].length; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        System.out.println("Original array is: ");
        for(int i = 0; i < arr.length; i ++) {
            for(int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j]+ " ");
            }
            System.out.println();
        }
        int trArray[][] =  new int[3][2];
        for(int i = 0; i < trArray.length; i ++) {
            for(int j = 0; j < trArray[i].length; j++) {
                trArray[j][i] =  arr[i][j];

            }
        }

        System.out.println("Transpose array is: ");

        for(int i = 0; i < trArray.length; i ++) {
            for(int j = 0; j < trArray[i].length; j++) {
                System.out.print(trArray[i][j] + " ");
            }
            System.out.println();
        }
    }

}
