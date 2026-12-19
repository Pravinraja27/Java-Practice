package arrays;

import java.util.Scanner;

public class Move_zeros_to_end {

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
        
        int pos=0;
        for(int i=0;i<n;i++) {
        	if(arr[i]!=0) {
        		int temp=arr[pos];
        		arr[pos]=arr[i];
        		arr[i]=temp;
        		pos++;
        	}
        }
        System.out.println("Move zeroes to end");
        System.out.print("[");
        for (int i=0;i<n-1;i++) {
            System.out.print(arr[i] + ", ");
        }
        System.out.println(arr[n - 1] + "]");
        
	}

}
//0,5,0,3,8,0,2