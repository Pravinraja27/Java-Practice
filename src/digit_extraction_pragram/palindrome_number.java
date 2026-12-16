package digit_extraction_pragram;
import java.util.*;
public class palindrome_number {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the digits: ");
		int num=sc.nextInt();
		int rev=0;
		int org=num;
		while(num>0) {
			int temp=num%10;
			rev=rev*10+temp;
			num=num/10;
		}
		System.out.println("The reverse value: "+rev);
		
		if(org==rev) {
			System.out.println(org+" is a palindrome");
		} else {
			System.out.println(org+" is not a palindrome");
		}

	}

}

