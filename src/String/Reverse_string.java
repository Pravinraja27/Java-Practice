package String;
import java.util.*;
public class Reverse_string {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter size : ");
		int n=sc.nextInt();
		char[] arr=new char[n];
		System.out.println("Enter values : ");
		for(int i=0;i<n;i++) {
			arr[i]=sc.next().charAt(0);
		}
		int left=0;
        int right=arr.length-1;
        while(left<right){
            char temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }
        System.out.print("Reverse String : ");
        for(int i=0;i<n;i++) {
        	System.out.print(arr[i]+" ");
        }
	}

}
