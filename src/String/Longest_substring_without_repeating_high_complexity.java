
package String;

import java.util.Scanner;

public class Longest_substring_without_repeating_high_complexity {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {

            String sub = "";

            for (int j = i; j < s.length(); j++) {

                char ch = s.charAt(j);

                if (sub.indexOf(ch) != -1) {
                    break;
                }

                sub = sub + ch;

                if (sub.length() > maxLength) {
                    maxLength = sub.length();
                }
            }
        }

        System.out.println("Longest substring length: " + maxLength);

        sc.close();
    }
}
