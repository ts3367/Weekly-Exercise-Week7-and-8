package org.example;

import java.util.Scanner;

public class Question6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        int digitCount = NumberChecker.countDigits(number);
        int[] digits = NumberChecker.getDigitsArray(number);
        int sumOfDigits = NumberChecker.sumOfDigits(digits);
        double sumOfSquares = NumberChecker.sumOfSquaresOfDigits(digits);
        boolean isHarshad = NumberChecker.isHarshadNumber(number, digits);
        int[][] digitFrequency = NumberChecker.getDigitFrequency(number);

        System.out.println("Count of digits: " + digitCount);
        System.out.print("Digits: ");
        for (int digit : digits) {
            System.out.print(digit + " ");
        }
        System.out.println();
        System.out.println("Sum of digits: " + sumOfDigits);
        System.out.println("Sum of squares of digits: " + sumOfSquares);
        System.out.println("Is Harshad number: " + isHarshad);
        System.out.println("Digit frequencies:");
        System.out.println("Digit Frequency");
        for (int i = 0; i < digitFrequency.length; i++) {
            System.out.println(digitFrequency[i][0] + "     " + digitFrequency[i][1]);
        }

        scanner.close();
    }
}

class NumberChecker {
    public static int countDigits(int number) {
        int value = Math.abs(number);

        if (value == 0) {
            return 1;
        }

        int count = 0;
        while (value > 0) {
            count++;
            value /= 10;
        }
        return count;
    }

    public static int[] getDigitsArray(int number) {
        int value = Math.abs(number);
        int count = countDigits(value);
        int[] digits = new int[count];

        if (value == 0) {
            digits[0] = 0;
            return digits;
        }

        for (int i = count - 1; i >= 0; i--) {
            digits[i] = value % 10;
            value /= 10;
        }

        return digits;
    }

    public static int sumOfDigits(int[] digits) {
        int sum = 0;

        for (int digit : digits) {
            sum += digit;
        }

        return sum;
    }

    public static double sumOfSquaresOfDigits(int[] digits) {
        double sum = 0;

        for (int digit : digits) {
            sum += Math.pow(digit, 2);
        }

        return sum;
    }

    public static boolean isHarshadNumber(int number, int[] digits) {
        int value = Math.abs(number);
        int sum = sumOfDigits(digits);

        if (sum == 0) {
            return false;
        }

        return value % sum == 0;
    }

    public static int[][] getDigitFrequency(int number) {
        int[] digits = getDigitsArray(number);
        int[] frequency = new int[10];

        for (int digit : digits) {
            frequency[digit]++;
        }

        int uniqueCount = 0;
        for (int count : frequency) {
            if (count > 0) {
                uniqueCount++;
            }
        }

        int[][] result = new int[uniqueCount][2];
        int index = 0;
        for (int digit = 0; digit < frequency.length; digit++) {
            if (frequency[digit] > 0) {
                result[index][0] = digit;
                result[index][1] = frequency[digit];
                index++;
            }
        }

        return result;
    }
}