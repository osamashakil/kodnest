import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        int arr[] = {32,45,45,33,7,8,5,34,23,53,22,45};
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a key: ");
        int key = sc.nextInt();
        for(int i = 0;  i < arr.length; i ++) {
            if(key == arr[i]){
                System.out.println("found");
                return;
            }
        }
        System.out.println("Key not found");






    }
}
