package array2D;

import java.util.Scanner;

public class Matrix_addition {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter number of rows in A : ");
		int m=sc.nextInt();
		System.out.print("Enter number of columns in A : ");
		int n=sc.nextInt();
		System.out.println();
		int[][] a=new int[m][n];
		for(int i=0;i<m;i++) {
			for(int j=0;j<n;j++) {
				System.out.print("Enter element row-"+(i+1)+" column-"+(j+1)+" : ");
				a[i][j]=sc.nextInt();
				
			}
		}
		
		System.out.println();
		System.out.println("A :");
		for(int i=0;i<m;i++) {
			for(int j=0;j<n;j++) {
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
		}
		System.out.println();
		System.out.print("Enter number of rows in B : ");
		int x=sc.nextInt();
		System.out.print("Enter number of columns in B : ");
		int y=sc.nextInt();
		System.out.println();
		int[][] b=new int[x][y];
		for(int i=0;i<x;i++) {
			for(int j=0;j<y;j++) {
				System.out.print("Enter element row-"+(i+1)+" column-"+(j+1)+" : ");
				b[i][j]=sc.nextInt();
				
			}
		}
		
		System.out.println();
		System.out.println("B :");
		for(int i=0;i<x;i++) {
			for(int j=0;j<y;j++) {
				System.out.print(b[i][j]+" ");
			}
			System.out.println();
		}
		System.out.println();
		int[][] sum=new int[m][n];
		if( m != x || n != y) {
			System.out.println("These matrics cannot be added!!!");
			return;
		}
		for(int i=0;i<m;i++) {
			for(int j=0;j<n;j++) {
				sum[i][j] = a[i][j] + b[i][j];
			}
		}
		System.out.println("Matrix Addition : ");
		for(int i=0;i<m;i++) {
			for(int j=0;j<n;j++) {
				System.out.print(sum[i][j]+" ");
			}
			System.out.println();
		}
		

	}

}
