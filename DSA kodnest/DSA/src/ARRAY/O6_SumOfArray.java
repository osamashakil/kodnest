package ARRAY;

public class O6_SumOfArray {
    public static void main(String[] args) {
        int arr[ ]= {2,3,54,3,2,2,3,2,221,12,1,2,23,213,123,23,21321,321,321,21,321,3,123,213,3,23,23,123,1};
        int sum = 0;
        for(int i = 0; i <= arr.length-1; i++) {
            sum = sum + arr[i];
        }
        System.out.println("Sum is: " + sum);


    }

}
