
package com.mycompany.csc229_211review_lab02hw;


import java.util.Scanner;

/**
 * Driver class to test Student.
 */
public class DriverClass {

    public static void main(String[] args) {

        Student std1 = new Student("James", 20);


        Scanner sc = new Scanner(System.in);
        System.out.print("Enter GPA: ");
        double gpa = sc.nextDouble();
        std1.setGpa(gpa);

        // Print student info
        System.out.println(std1);

    }
}
