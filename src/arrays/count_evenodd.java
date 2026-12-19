package arrays;

import java.util.Scanner;

public class count_evenodd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter array size : ");
		int n=sc.nextInt();
		int[] arr=new int[n];
		
		for(int i=0;i<n;i++) {
			System.out.print("Enter value "+(i+1)+" : ");
			arr[i]=sc.nextInt(); 
		}
		int even=0;
		int odd=0;
		for(int i=0;i<n;i++) {
			if(arr[i]%2==0) {
				even++;
			} else {
				odd++;
			}
		}
		System.out.println("Total number of even numbers : "+even);
		System.out.println("Total number of odd numbers : "+odd);
		

	}

}
