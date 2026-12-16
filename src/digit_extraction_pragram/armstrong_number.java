package digit_extraction_pragram;
import java.util.*;
public class armstrong_number {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the value: ");
		int num=sc.nextInt();
		int arm=0;
		int org=num;
		int digits=0;
		while(num>0) {
			num=num/10;
			digits++;
		}
		int temp=org;
		while(temp>0) {
			int last=temp%10;
			int power=(int) Math.pow(last, digits);
			arm=arm+power;
			temp=temp/10;
		}
		System.out.println("The armstrong value is "+arm);
		
		if(org==arm) {
			System.out.println(org+" is a armstrong number");
		} else {
			System.out.println(org+" is not a armstrong number");
		}
	}

}
