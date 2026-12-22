package regular_expression;

import java.util.Scanner;

public class Replace_vowels {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);

        System.out.print("Enter your string: ");
        String str=sc.nextLine();
        String Result=str.replaceAll("[AEIOUaeiou]","\\$");
        System.out.println(Result);

	}

}
