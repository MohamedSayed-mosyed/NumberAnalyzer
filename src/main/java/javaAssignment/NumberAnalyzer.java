

package javaAssignment;

import java.util.Scanner;

public class NumberAnalyzer {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n===== Number Analyzer Menu =====");
            System.out.println("1. Print Numbers Descending");
            System.out.println("2. Print Even or Odd");
            System.out.println("3. Check Number Type");
            System.out.println("4. Calculate Sum");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    printNumbersDescending();
                    break;

                case 2:
                    printEvenOrOdd();
                    break;

                case 3:
                    System.out.print("Enter a number: ");
                    int number = input.nextInt();

                    System.out.println("Number Type = "
                            + checkNumberType(number));
                    break;

                case 4:
                    System.out.print("Enter first number: ");
                    int number1 = input.nextInt();

                    System.out.print("Enter second number: ");
                    int number2 = input.nextInt();

                    int result = calculateSum(number1, number2);

                    System.out.println("Sum = " + result);
                    break;

                case 5:
                    System.out.println("Thank you! Goodbye.");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");

            }

        } while (choice != 5);

        input.close();

    }

    // Method 1
    /**
     * Prints the numbers from 10 down to 1, each number on its own line.
     * It uses a for loop that starts at 10 and decreases by one every round.
     */
    public static void printNumbersDescending() {

        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }

    }

    // Method 2
    /**
     * Goes through the numbers from 1 to 10 and prints each one
     * together with a label saying if it is Even or Odd.
     * A number is even when dividing it by 2 leaves no remainder.
     */
    public static void printEvenOrOdd() {

        for (int i = 1; i <= 10; i++) {

            if (i % 2 == 0) {
                System.out.println(i + " -> Even");
            } else {
                System.out.println(i + " -> Odd");
            }

        }

    }

    // Method 3
    /**
     * Checks the sign of a number and tells us what kind it is.
     *
     * @param number the integer entered by the user
     * @return "Positive" if the number is greater than 0,
     * "Negative" if it is less than 0, or "Zero" if it equals 0
     */
    public static String checkNumberType(int number) {

        if (number > 0) {
            return "Positive";
        } else if (number < 0) {
            return "Negative";
        } else {
            return "Zero";
        }

    }

    // Method 4
    /**
     * Adds two integers together and gives back the total.
     *
     * @param number1 the first integer to add
     * @param number2 the second integer to add
     * @return the sum of number1 and number2
     */
    public static int calculateSum(int number1, int number2) {

        return number1 + number2;

    }

}







