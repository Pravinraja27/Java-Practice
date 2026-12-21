package String;

import java.util.Scanner;

public class String_space {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String str1 = sc.nextLine();
        System.out.println("String with space : ");
        for(int i=0;i<str1.length();i++) {
        	System.out.print(str1.charAt(i)+" ");
        }

	}

}
