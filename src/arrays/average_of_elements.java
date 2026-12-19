package arrays;

import java.util.Scanner;

public class average_of_elements {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter array size : ");
		int n=sc.nextInt();
		int[] arr=new int[n];
		
		for(int i=0;i<n;i++) {
			System.out.print("Enter value "+(i+1)+" : ");
			arr[i]=sc.nextInt(); 
		}
		int average=0;
		int sum=0;
		for(int i=0;i<n;i++) {
			sum+=arr[i];
		}
		System.out.println();
		System.out.print("The average of elements in the array : ");
		average=sum/n;
		System.out.println(average);
		sc.close();
	}

}
