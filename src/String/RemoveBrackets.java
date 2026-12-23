package String;

import java.util.Scanner;

public class RemoveBrackets {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str=sc.nextLine();
        String result=str.replaceAll("[()\\[\\]{}]", "");
        System.out.println("String after removing brackets: " + result);

        sc.close();
    }
}