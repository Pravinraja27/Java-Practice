package Basics;

import java.util.Scanner;

public class Triangle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter three sides: ");

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a > 0 && b > 0 && c > 0 &&
            a + b > c &&
            b + c > a &&
            a + c > b) {

            System.out.println("Triangle is possible");

        } else {

            System.out.println("Triangle is not possible");

        }

        sc.close();
    }
}
