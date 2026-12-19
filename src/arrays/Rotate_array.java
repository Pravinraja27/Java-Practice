package arrays;

import java.util.Scanner;

public class Rotate_array {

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
        System.out.print("Enter number of rotations to right : ");
        int k=sc.nextInt();
        for(int i=0;i<k;i++) {
        	int first=arr[0];
        	arr[0]=arr[n-1];
        	for(int j=1;j<n;j++) {
        		int second=arr[j];
        		arr[j]=first;
        		first=second;
        	}
        }
        System.out.println("Rotation of elements");
        System.out.print("[");
        for (int i=0;i<n-1;i++) {
            System.out.print(arr[i] + ", ");
        }
        System.out.println(arr[n - 1] + "]");

	}

}
