package String;

import java.util.Scanner;

public class O3_PRactice {
    public static void main(String[] args) {
        String s ="kodNest";

        int l = s.length();

        for(int i = 0; i<l;i++) {
            String temp = " ";

            for(int j = i; j<l; j++){
                temp = temp + s.charAt(j);
                System.out.println(temp);
            }
            System.out.println();
        }
    }
}
