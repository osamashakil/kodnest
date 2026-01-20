import java.util.Arrays;
import java.util.Scanner;

public class Selection {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of  element: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Your arrays is : " + Arrays.toString(arr));
        selectionSort(arr);
        System.out.println("After sorting: " + Arrays.toString(arr));

    }

    public static void selectionSort(int arr[]) {
        for(int i = 0; i <= arr.length-2; i++) {
            int min = arr[i];
            int pos = i;
            for(int j = i +1; j <= arr.length-1; j++) {
                if(arr[j] < min) {
                   min = arr[j];
                    pos = j;
                }


            }
            int temp = arr[i];
            arr[i] = arr[pos];
            arr[pos] = temp;

        }

    }
}
