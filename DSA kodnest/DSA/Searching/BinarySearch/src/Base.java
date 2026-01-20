import java.util.Scanner;

public class Base {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array Length.");
        int arr[] = new int[sc.nextInt()];
        System.out.println("Enter " + arr.length+ "Elements.");
        for(int i = 0; i < arr.length; i++) {
             arr[i] = sc.nextInt();
        }
        System.out.println("Enter key to search!");
        int key = sc.nextInt();

        // Binary search
        int low = 0;
        int high = arr.length-1;
        while(low <= high) {
            int mid = (low+high)/2;
            if(key == arr[mid]) {
                System.out.println("Key is found at index " + mid);
                return;
            } else if(key < arr[mid]) {
                high = mid -1;
            } else {
                low = mid +1;
            }

        }
        System.out.println("Key not found");

    }
}
