package regular_expression;
import java.util.*;
public class Email_validater {

	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);

	        System.out.print("Enter your email: ");
	        String email=sc.nextLine();

	        String regex="^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";

	        if (email.matches(regex)) {
	            System.out.println("Valid Email Address");
	        } else {
	            System.out.println("Invalid Email Address");
	        }

	        sc.close();

	}

}
