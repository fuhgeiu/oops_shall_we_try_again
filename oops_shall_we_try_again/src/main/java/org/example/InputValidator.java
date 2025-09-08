package org.example;

import java.util.Scanner;

public class InputValidator {

    public int getValidInteger(int lowerBound, int upperBound, String prompt, String errorMessage,boolean print,String SuccesfulMessage) {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.print(prompt);

            if (scanner.hasNextInt()) {

                int value = scanner.nextInt();
                if (value >= lowerBound && value <= upperBound) {

                    if (print) {System.out.println(SuccesfulMessage); System.out.print(value); return value;}

                    else return value;
                }

                else {

                    System.out.println(errorMessage);
                }

            } else {

                System.out.println("Invalid input. Please enter an integer.");
                scanner.next();
            }
        }
    }
}