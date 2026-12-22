package regular_expression;
import java.util.*;
import java.util.regex.*;

public class Split_data {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String str1 = sc.nextLine();
        Pattern p=Pattern.compile("[0-9]+");//storing
        Matcher m=p.matcher(str1);//searching
        if(m.find()) {
        	System.out.println("Number Found : "+m.group());
        }
	}

}
