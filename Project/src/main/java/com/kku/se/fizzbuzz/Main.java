package com.kku.se.fizzbuzz;

/**
 * Entry point that prints FizzBuzz output for integers 1 through 100.
 */
public class Main {

    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            System.out.println(FizzBuzz.convert(i));
        }
    }
}
