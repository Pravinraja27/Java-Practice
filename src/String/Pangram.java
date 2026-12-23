package String;
import java.util.*;
public class Pangram {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the string : ");
		String str=sc.nextLine();
		int[] arr=new int[26];
		for(int i=0;i<str.length();i++) {
			char ch=Character.toLowerCase(str.charAt(i));
			if(ch>='a' && ch<='z') {
				arr[ch-'a']++;
			}
		}
		boolean result=true;
		for(int i=0;i<26;i++) {
			if(arr[i]==0) {
				result=false;
				break;
			}
		}
		if(result) {
			System.out.println("The given string is a pangram");
		} else {
			System.out.println("The given string is not a pangram");
		}
	}

}
//The quick brown fox jumps over the lazy dog