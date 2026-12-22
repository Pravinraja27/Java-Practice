package String;

import java.util.Scanner;

public class Anagram {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string 1 : ");
        String str1=sc.nextLine();
        System.out.print("Enter String 2 : ");
        String str2=sc.nextLine();
        int[] arr=new int[26];
        boolean flag=true;
        if(str1.length()!=str2.length()) {
        	System.out.println("Length does not match");
        	return;
        }
        
        for(int i=0;i<str1.length();i++) {
        	arr[str1.charAt(i)-'a']++;
        	arr[str2.charAt(i)-'a']--;
        }
        for(int i=0;i<26;i++) {
        	if(arr[i]!=0) {
        		flag=false;
        		break;
        	}
        }
        if(flag) {
        	System.out.println("The given string is anagram");
        }else {
        	System.out.println("The given string is not anagram");
        }

	}

}
