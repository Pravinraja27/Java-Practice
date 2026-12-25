package christmasday1;
import java.util.*;
public class Count_starting_with_vowels {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Number of Strings : ");
		int n=sc.nextInt();
		sc.nextLine();
		String[] arr=new String[n];
		for(int i=0;i<n;i++) {
			System.out.print("Enter string "+(i+1)+" : ");
			arr[i]=sc.nextLine();
		}
		int count=0;
		
		for(int i=0;i<n;i++) {
			char ch=Character.toLowerCase(arr[i].charAt(0));
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
				count++;
			}
		}
		System.out.println("Total number of strings starting with vowels : "+count);

	}

}
