/**
 *  Java program to find whether number is odd or even.
 */
package com.myoperators;

/**
 *  Main class.
 */
public class Main {

    // Main method to start java program.
    public static void main(String[] args) {

        // Numbers to check.
        int number = 10;
        int number1 = 7;
        int number2 = 12;
        int number3 = 15;
        int number4 = 18;

        // Ternary operator (condition) ? true : false.
        System.out.println ("Number is " + ((number % 2 == 0) ? "Even": "Odd"));
        System.out.println ("Number1 is " + ((number1 % 2 == 0) ? "Even": "Odd"));
        System.out.println ("Number2 is " + ((number2 % 2 == 0) ? "Even": "Odd"));
        System.out.println ("Number3 is " + ((number3 % 2 == 0) ? "Even": "Odd"));
        System.out.println ("Number4 is " + ((number4 % 2 == 0) ? "Even": "Odd"));

    }
}