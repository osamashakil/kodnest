package anatomyOfMain;

public class Main {
    public static void main(String[] args) {
        System.out.println(args);

        int arr[] = {3, 4, 5, 35, 3};
        int sum = findSum(arr);
        System.out.println(sum);
    }

    public static int findSum(int arr[]) {
        int sum = 0;
        for(int i = 0; i < arr.length; i ++) {
            sum =  sum + arr[i];

        }
        return sum;


    }
}


