package String;

import java.util.Scanner;

public class Remove_all_characters_except_Alphabets {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the string : ");
		String str=sc.nextLine();
		String result=str.replaceAll("[^a-zA-Z]","");
		System.out.print("Only alphabet string : "+result);

	}

}
