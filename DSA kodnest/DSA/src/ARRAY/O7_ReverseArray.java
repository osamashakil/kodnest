package ARRAY;

import java.util.Scanner;

public class O7_ReverseArray {
    public static void main(String[] args) {
        int arr[] = new int[5];
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter " + arr.length + " integer to insert in array: ");
        for (int i = 0; i <= arr.length - 1; i++) {
            arr[i] = scan.nextInt();
        }
        System.out.println("Your original array is: ");
        for (int i = 0; i <= arr.length - 1; i++) {
            System.out.print(arr[i] + " ");
        }

        int revArr[] = new int[5];
        for(int j = arr.length-1; j >=0; j-- ) {
            revArr[j] = arr[j];
        }
        
        System.out.println("\nyour revArray is: ");
        for(int j = 0;j <= revArr.length-1; j++) {
            System.out.print(revArr[j]+ " ");
        }














    }

}

