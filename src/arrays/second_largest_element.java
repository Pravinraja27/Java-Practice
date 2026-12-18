package arrays;

import java.util.Scanner;

public class second_largest_element {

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
		
		int max=arr[0];
		int sec=0;
		for(int i=1;i<n;i++) {
			if(max<arr[i]) {
				int temp=max;
				max=arr[i];
				sec=temp;
			} else if(arr[i]>sec && arr[i]!=max) {
				sec=arr[i];
			}
		}
		System.out.print("Second largest element : "+sec);

	}

}
