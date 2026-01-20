package ARRAY;

public class O8_minimumElement {
    public static void main(String[] args) {
        int arr[] = {33,43,23,623,1,4500};
        int max = arr[0];
        for(int  i = 0; i <= arr.length-1; i++) {
            if(arr[i] > max) {
               max = arr[i];

            }
        }
        System.out.println("Max is: " + max);
    }

}
