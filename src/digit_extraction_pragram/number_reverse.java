package digit_extraction_pragram;
import java.util.*;
public class number_reverse {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the digits: ");
		int num=sc.nextInt();
		int rev=0;
		while(num>0) {
			int temp=num%10;
			rev=rev*10+temp;
			num=num/10;
		}
		System.out.println("The reverse value: "+rev);

	}

}
