package methods;
import java.util.*;
public class Method {
	static Scanner sc=new Scanner(System.in);
	static int sum(int a,int b) {
		return a+b;
	}
	
	public static void main(String[] args) {
		System.out.print("Enter value A : ");
		int a=sc.nextInt();
		System.out.print("Enter Value B : ");
		int b=sc.nextInt();
		System.out.println("The sum of A and B : "+sum(a,b));
	}

}
