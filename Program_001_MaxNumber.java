package JAVA_BASIC_PROGRAMS;

import java.util.Scanner;

public class Program_001_MaxNumber {
    public static void main(String[] args) {
        System.out.println("Give me any three numbers to find the Max out of it");

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        System.out.println("Your Inputs are " + a + " " + b + " " + c);
        if (a > b && a > c) {
            System.out.println("Max Number is " + a);
        }
        if (b > c && b > a) {
            System.out.println("Max Number is " + b);
        }
        if (c > a && c > b) {
            System.out.println("Max Number is " + c);
        }

    }
}
