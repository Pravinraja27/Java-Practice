package String;

import java.util.Scanner;

public class Hash_string {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String str1 = sc.nextLine();
        System.out.println("With hashing :");
        for(int i=0;i<str1.length();i++) {
        	char ch=str1.charAt(i);
        	if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {
        		System.out.print("#");
        	}else {
        		System.out.print(ch);
        	}
        }
        
	}

}
