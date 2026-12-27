package christmasday1;
import java.util.*;
public class Particular_string_in_Strings {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number of Strings : ");
        int n=sc.nextInt();
        String[] arr=new String[n];
        System.out.println("Enter Strings : ");
        for (int i=0;i<n;i++) {
            System.out.print((i + 1) + " : ");
            arr[i]=sc.next();
        }
        boolean[] visited=new boolean[n];
        for (int i=0;i<n;i++) {
            if (visited[i]) {
                continue;
            }
            int count=1;
            for (int j=i+1;j<n;j++) {
                if (arr[i].equals(arr[j])) {
                    count++;
                    visited[j] = true;
                }
            }

            System.out.println(arr[i] + " : " + count);
        }
    }
}
