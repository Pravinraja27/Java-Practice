package arrays;
import java.util.*;
public class Second_smallest_element {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
        System.out.print("Enter array size : ");
        int n=sc.nextInt();
        if (n<2) {
            System.out.println("Second smallest element not possible");
            sc.close();
            return;
        }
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
        int min=Integer.MAX_VALUE;
        int sec=Integer.MAX_VALUE;
        for (int i=0;i<n;i++) {
            if (arr[i]<min) {
                sec=min;
                min=arr[i];
            } else if (arr[i]<sec && arr[i]!=min) {
                sec = arr[i];
            }
        }
        if (sec==Integer.MAX_VALUE) {
            System.out.println("Second smallest element does not exist");
        } else {
            System.out.println("Second smallest element : " + sec);
        }

        sc.close();

	}

}
