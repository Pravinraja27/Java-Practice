package digit_extraction_pragram;
import java.util.*;
public class countdigits {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the value: ");
		int num=sc.nextInt();
		int count=0;
		while(num>0) {
			num=num/10;
			count++;
		}
		System.out.println("Total digits: "+count);
		

	}

}
