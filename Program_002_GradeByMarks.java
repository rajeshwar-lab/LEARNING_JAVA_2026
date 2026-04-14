package JAVA_BASIC_PROGRAMS;

import java.util.Scanner;

public class Program_002_GradeByMarks {
    public static void main(String[] args) {
        System.out.println("Enter your marks");
        Scanner sc = new Scanner(System.in);
        int marks = sc.nextInt();
        if (marks >= 90 && marks <= 100) {
            System.out.println("Your Grade is A");
        } else if (marks >= 80 && marks <= 89) {
            System.out.println("Your Grade is B");
        } else if (marks >= 70 && marks <= 79) {
            System.out.println("Your Grade is C");
        } else if (marks >= 35 && marks <= 69) {
            System.out.println("Your Grade is D");
        } else if (marks >= 0 && marks < 35) {
            System.out.println("You have failed");
        } else {
            System.out.println("The entered marks are Invalid");
        }
    }
}
