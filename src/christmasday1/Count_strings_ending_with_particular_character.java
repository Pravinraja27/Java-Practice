package christmasday1;

import java.util.Scanner;

public class Count_strings_ending_with_particular_character {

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
		System.out.print("Enter the character : ");
		char demo=sc.next().charAt(0);
		for(int i=0;i<n;i++) {
			char ch=Character.toLowerCase(arr[i].charAt(arr[i].length()-1));
			if(ch==demo) {
				count++;
			}
		}
		System.out.println("Total number of strings ending with "+demo+" : "+count);


	}

}
