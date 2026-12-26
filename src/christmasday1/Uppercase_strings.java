package christmasday1;

import java.util.Scanner;

public class Uppercase_strings {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n=sc.nextInt();
        String[] arr=new String[n];
        System.out.println("Enter the strings:");
        for (int i=0;i<n;i++) {
            arr[i]=sc.next();
        }
        for (int i=0;i<n;i++) {
            arr[i]=arr[i].toUpperCase();
        }
        System.out.println("Strings in Uppercase:");
        for (int i=0;i<n;i++) {
            System.out.println(arr[i]);
        }
    }
}