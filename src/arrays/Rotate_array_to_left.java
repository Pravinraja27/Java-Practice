package arrays;

import java.util.Scanner;

public class Rotate_array_to_left {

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
        System.out.print("Enter number of rotations to left : ");
        int k=sc.nextInt();
        for(int i=0;i<k;i++) {
        	int last=arr[n-1];
        	arr[n-1]=arr[0];
        	for(int j=n-2;j>=0;j--) {
        		int lastbefore=arr[j];
        		arr[j]=last;
        		last=lastbefore;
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
