package christmasday1;
import java.util.*;
public class Longest_shortest_string {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
        System.out.print("Enter number of strings: ");
        int n=sc.nextInt();
        String arr[]=new String[n];
        System.out.println("Enter the strings:");
        for (int i=0;i<n;i++) {
            arr[i]=sc.next();
        }
        String longest=arr[0];
        String shortest=arr[0];
        for (int i=1;i<n;i++) {
            if (arr[i].length()>longest.length()) {
                longest=arr[i];
            }
            if (arr[i].length()<shortest.length()) {
                shortest=arr[i];
            }
        }
        System.out.println("Longest String: " + longest);
        System.out.println("Shortest String: " + shortest);

	}

}
