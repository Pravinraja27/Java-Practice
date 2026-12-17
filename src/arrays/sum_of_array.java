package arrays;
import java.util.*;
public class sum_of_array {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter array size : ");
		int n=sc.nextInt();
		int[] arr=new int[n];
		
		for(int i=0;i<n;i++) {
			System.out.print("Enter value "+(i+1)+" : ");
			arr[i]=sc.nextInt(); 
		}
		
		System.out.println("Array");
		for(int i=0;i<n;i++) {
			System.out.print(arr[i]+" ");
		}
		System.out.println();
		System.out.println("In list form");
		System.out.print("[");
		for(int i=0;i<n-1;i++) {
			System.out.print(arr[i]+", ");
		}
		System.out.println(arr[n-1]+"]");
		
		System.out.print("Sum of Array : ");
		
		int sum=0;
		for(int i=0;i<n;i++) {
			sum+=arr[i];
		}
		System.out.print(sum);

	}

}
