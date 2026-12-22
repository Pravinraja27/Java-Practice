package String;
import java.util.*;
public class Longest_subsring_without_repeating {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter String : ");
		String str=sc.nextLine();
		
		int[] arr=new int[128];
		for(int i=0;i<128;i++) {
			arr[i] = -1;
		}
		
		int left = 0;
		int maxlen = 0;
		
		for(int right=0;right<str.length();right++) {
			char ch=str.charAt(right);
			
			if(arr[ch]>=left) {
				left=arr[ch]+1;
			}
			
			arr[ch]=right;
			
			int currentlen = right-left+1;
			if(currentlen>maxlen) {
				maxlen=currentlen;
			}
		}
		System.out.print("Length of longest substring without repeating letters : "+maxlen);
	}

}
