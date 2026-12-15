package Basics;
import java.util.*;
public class swap {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int temp;
		System.out.println("Before Swap: a = "+a+" b = "+b);
		temp=a;
		a=b;
		b=temp;
		System.out.println("After Swap: a = "+a+" b = "+b);

	}

}
