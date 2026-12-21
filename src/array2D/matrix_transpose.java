package array2D;

import java.util.Scanner;

public class matrix_transpose {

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
		System.out.println("Transpose Matrix : ");
		int[][] trans=new int[m][n];
		for(int i=0;i<m;i++) {
			for(int j=0;j<n;j++) {
				trans[i][j]=arr[j][i];
			}
		}
		for(int i=0;i<m;i++) {
			for(int j=0;j<n;j++) {
				System.out.print(trans[i][j]+" ");
			}
			System.out.println();
		}
	}

}
