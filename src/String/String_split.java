package String;
import java.util.*;
public class String_split {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String str1 = sc.nextLine();
        String arr1[]=str1.split(" ");
        System.out.println("Access Sentence Word by Word :");
        for(int i=0;i<arr1.length;i++) {
        	System.out.println(arr1[i]);
        }
        System.out.println();
        System.out.print("Enter a sentence (With Commas) : ");
        String str2 = sc.nextLine();
        String arr2[]=str2.split(",");
        System.out.println("Access Sentence Word by Word :");
        for(int i=0;i<arr2.length;i++) {
        	System.out.println(arr2[i]);
        }
	}

}
