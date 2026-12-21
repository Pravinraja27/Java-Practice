package array2D;
import java.util.*;
public class Sum_of_diagonal {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter number of rows : ");
		int m=sc.nextInt();
		System.out.print("Enter number of columns : ");
		int n=sc.nextInt();
		System.out.println();
		int[][] arr=new int[m][n];
		for(int i=0;i<m;i++) {
			for(int j=0;j<n;j++) {
				System.out.print("Enter element row-"+(i+1)+" column-"+(j+1)+" : ");
				arr[i][j]=sc.nextInt();
				
			}
		}
		
		System.out.println();
		System.out.println("2D ARRAY :");
		for(int i=0;i<m;i++) {
			for(int j=0;j<n;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		System.out.println();
		System.out.print("Sum of main diagonal : ");
		int sum=0;
		for(int i=0;i<n;i++) {
			sum+=arr[i][i];
		}
		System.out.println(sum);
	}

}
