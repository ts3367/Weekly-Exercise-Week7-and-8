package org.example;

import java.util.Scanner;
public class Question1 {
    static double calculateSimpleInterest(double principal, double rate, double time) {
        return (principal * rate * time) / 100;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Principal amount: ");
        double principal = sc.nextDouble();

        System.out.print("Enter Rate of Interest (%): ");
        double rate = sc.nextDouble();

        System.out.print("Enter Time (years): ");
        double time = sc.nextDouble();

        double si = calculateSimpleInterest(principal, rate, time);

        System.out.printf("%nThe Simple Interest is %.2f for Principal %.2f, Rate of Interest %.2f and Time %.2f%n",
                si, principal, rate, time);

        sc.close();
    }
}




