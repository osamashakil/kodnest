package ARRAY.dsaArray;

import java.util.Scanner;

public class O1Basic {
    public static void main(String[] args) {
        System.out.println("Enter size of an Array: ");
        Scanner sc =  new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i = 0; i < n; i++) {
           arr[i] = sc.nextInt();
        }

        for(int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
