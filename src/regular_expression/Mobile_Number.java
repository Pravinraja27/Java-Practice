package regular_expression;
import java.util.*;
public class Mobile_Number {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        System.out.print("Enter Mobile Number : ");
	        String str = sc.nextLine();

	        if(str.matches("[0-9]{10}")) {
	        	System.out.println("Vaild Mobile Number");
	        } else {
	        	System.out.println("Invalid Mobile Number");
	        }

	}

}
