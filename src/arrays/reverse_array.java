package arrays;

import java.util.Scanner;

public class reverse_array {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter array size : ");
		int n=sc.nextInt();
		int[] arr=new int[n];
		
		for(int i=0;i<n;i++) {
			System.out.print("Enter value "+(i+1)+" : ");
			arr[i]=sc.nextInt(); 
		}
		
		System.out.println("In list form");
		System.out.print("[");
		for(int i=0;i<n-1;i++) {
			System.out.print(arr[i]+", ");
		}
		System.out.println(arr[n-1]+"]");
		
		System.out.println("Reverse array");
		System.out.print("[");
		for(int i=n-1;i>0;i--) {
			System.out.print(arr[i]+", ");
		}
		System.out.println(arr[0]+"]");

	}

}
