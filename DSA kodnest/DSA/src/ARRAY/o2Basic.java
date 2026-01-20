package ARRAY;

import java.util.Scanner;

public class o2Basic {
    public static void main(String[] args) {
        int a[] = new int[5];
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < 5; i++) {
            System.out.print("Enter " + i +" element: ");
            a[i] = sc.nextInt();
        }
        int l = a.length;

    }
}
