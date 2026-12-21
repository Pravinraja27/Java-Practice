package String;

import java.util.Scanner;

public class String_reverse {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String str1 = sc.nextLine();
        for(int i=str1.length()-1;i>=0;i--) {
        	System.out.print(str1.charAt(i));
        }

	}

}
