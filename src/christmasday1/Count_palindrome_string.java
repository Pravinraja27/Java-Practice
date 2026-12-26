package christmasday1;
import java.util.*;
public class Count_palindrome_string {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter number of Strings : ");
		int n=sc.nextInt();
		String[] arr=new String[n];
		System.out.println("Enter Strings : ");
		for(int i=0;i<n;i++) {
			System.out.print((i+1)+" : ");
			arr[i]=sc.next();
		}
		int count=0;
		for(int i=0;i<n;i++) {
			String og=arr[i];
			String rev="";
			for(int j=arr[i].length()-1;j>=0;j--) {
				rev+=og.charAt(j);
			}
			if(og.equalsIgnoreCase(rev)) {
				count++;
			}
		}
		System.out.println("Total numbers of palindrome strings : "+count);
		

	}

}
