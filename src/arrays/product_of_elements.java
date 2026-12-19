package arrays;

import java.util.Scanner;

public class product_of_elements {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter array size : ");
		int n=sc.nextInt();
		int[] arr=new int[n];
		
		for(int i=0;i<n;i++) {
			System.out.print("Enter value "+(i+1)+" : ");
			arr[i]=sc.nextInt(); 
		}
		long product=1;
		System.out.println();
		System.out.print("Product of elements : ");
		for(int i=0;i<n;i++) {
			product*=arr[i];
		}
		System.out.print(product);
		sc.close();
	}

}
