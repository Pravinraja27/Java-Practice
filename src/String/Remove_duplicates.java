package String;
import java.util.*;
public class Remove_duplicates {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string : ");
        String str=sc.nextLine();
        String og="";
        for(int i=0;i<str.length();i++) {
        	char ch=str.charAt(i);
        	if(og.indexOf(ch)==-1) {
        		og=og+ch;
        	}
        }
        System.out.println("Original String : "+og);
	}

}
