package christmasday1;
import java.util.*;
public class Count_strings_more_than_5_characters {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
        System.out.print("Enter number of strings: ");
        int n=sc.nextInt();
        String arr[]=new String[n];
        System.out.println("Enter the strings:");
        for (int i=0;i<n;i++) {
            arr[i]=sc.next();
        }
        int count=0;
        for (int i=0;i<n;i++) {
            if (arr[i].length()>5) {
                count++;
            }
        }
        System.out.println("Count of strings having more than 5 characters: " + count);

	}

}
