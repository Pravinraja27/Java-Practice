package digit_extraction_pragram;
import java.util.*;
public class digit_space {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Value : ");
		int num=sc.nextInt();
		System.out.println();
		int rev=0;
		while(num>0) {
			int temp=num%10;
			rev=rev*10+temp;
			num=num/10;
		}
		System.out.println("In Reverse : "+rev);
		System.out.print("Values with space : ");
		while(rev>0) {
			System.out.print(rev%10+" ");
			rev=rev/10;
		}
		
		sc.close();
	}

}
