package com.kku.se.fizzbuzz;

/**
 * Converts numbers 1 to 100 according to FizzBuzz rules.
 */
public class FizzBuzz {

    /**
     * Converts a single integer to its FizzBuzz representation.
     *
     * @param number the integer value to convert
     * @return "FizzBuzz", "Fizz", "Buzz", or the number as a string
     */
    public static String convert(int number) {
        if (number % 3 == 0 && number % 5 == 0) {
            return "FizzBuzz";
        }

        // TODO (Thankhun_3010): Return "Fizz" when number is divisible by 3

        if (number % 5 == 0) {
            return "Buzz";
        }

        if (number % 3 == 0) {
            return "Fizz";
        }

        return String.valueOf(number);
    }
}
