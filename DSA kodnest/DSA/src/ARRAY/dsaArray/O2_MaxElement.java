package ARRAY.dsaArray;

import java.util.Scanner;

public class O2_MaxElement {
    public static void main(String[] args) {
        System.out.println("Enter size of an Array: ");
        Scanner sc =  new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
//        System.out.println("Your arrays elements are: ");
//        for(int i = 0; i < n; i++) {
//            System.out.print(arr[i] + " ");
//        }
        int max = arr[0];
        for(int i = 0; i < n; i++) {
            if(arr[i] > max){
                max = arr[i];
                System.out.println("\nMaximum element is: " + max);
            }
        }
    }
}

