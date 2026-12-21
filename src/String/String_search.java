package String;

import java.util.Scanner;

public class String_search {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String str1 = sc.nextLine();
        System.out.print("Enter Search Character : ");
        char ch=sc.next().charAt(0);
        boolean found=false;
        for(int i=0;i<str1.length();i++) {
        	if(str1.charAt(i)==ch) {
        		found=true;
        		break;
        	}
        }
        if(found) {
        	System.out.println("Character Found!!!");
        }else {
        	System.out.println("Character Not Found???");
        }

	}

}
