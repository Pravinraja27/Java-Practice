package arrays;

import java.util.Scanner;

public class Desending_order {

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
        for(int i=0;i<n;i++) {
        	for(int j=i+1;j<n;j++) {
        		if(arr[i]<arr[j]) {
        			int temp=arr[i];
        			arr[i]=arr[j];
        			arr[j]=temp;
        		}
        	}
        	
        }
        System.out.println("Desending order");
        System.out.print("[");
        for (int i=0;i<n-1;i++) {
            System.out.print(arr[i] + ", ");
        }
        System.out.println(arr[n - 1] + "]");
        sc.close();

	}

}
