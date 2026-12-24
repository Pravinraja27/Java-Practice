package arrays;

import java.util.Scanner;

public class Remove_duplicates {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
        System.out.print("Enter array size : ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        for (int i=0;i<n;i++) {
            System.out.print("Enter value " + (i + 1) + " : ");
            arr[i]=sc.nextInt();
        }
        System.out.println("In list form");
        System.out.print("[");
        for (int i=0;i<n-1;i++) {
            System.out.print(arr[i] + ", ");
        }
        System.out.println(arr[n - 1] + "]");
        

        for (int i = 0; i < arr.length; i++) {

            boolean found = false;

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] == arr[j]) {
                    found = true;
                    break;
                }
            }

            if (found) {
                System.out.println(arr[i]);
            }
        }

	}

}
