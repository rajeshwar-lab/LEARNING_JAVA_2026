package JAVA_BASIC_PROGRAMS;

import java.util.Scanner;

public class Program_003_Table {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number to print it's Table");
        int table = sc.nextInt();
        int i;
        for (i = 1; i <= 10; i++) {
            System.out.println(table + "X" + i + "=" + table * i);
        }

    }
}
