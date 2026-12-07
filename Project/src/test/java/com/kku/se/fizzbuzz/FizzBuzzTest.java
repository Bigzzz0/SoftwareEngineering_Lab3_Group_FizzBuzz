package com.kku.se.fizzbuzz;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FizzBuzzTest {

    @Test
    void shouldReturnNumberAsStringForRegularNumbers() {
        assertEquals("1", FizzBuzz.convert(1));
        assertEquals("2", FizzBuzz.convert(2));
        assertEquals("4", FizzBuzz.convert(4));
        assertEquals("7", FizzBuzz.convert(7));
        assertEquals("97", FizzBuzz.convert(97));
        assertEquals("98", FizzBuzz.convert(98));
    }

    @Test
    void shouldReturnFizzBuzzForMultiplesOfThreeAndFive() {
        assertEquals("FizzBuzz", FizzBuzz.convert(15));
        assertEquals("FizzBuzz", FizzBuzz.convert(30));
        assertEquals("FizzBuzz", FizzBuzz.convert(45));
        assertEquals("FizzBuzz", FizzBuzz.convert(60));
        assertEquals("FizzBuzz", FizzBuzz.convert(75));
        assertEquals("FizzBuzz", FizzBuzz.convert(90));
    }

    // TODO (Thankhun_3010): Add unit tests for multiples of 3 ("Fizz")

    @Test
    void shouldReturnBuzzForMultiplesOfFive() {
        assertEquals("Buzz", FizzBuzz.convert(5));
        assertEquals("Buzz", FizzBuzz.convert(10));
        assertEquals("Buzz", FizzBuzz.convert(20));
        assertEquals("Buzz", FizzBuzz.convert(25));
        assertEquals("Buzz", FizzBuzz.convert(100));


        
    }

        @Test
    void shouldReturnFizzForMultiplesOfThree() {
        assertEquals("Fizz", FizzBuzz.convert(3));
        assertEquals("Fizz", FizzBuzz.convert(6));
        assertEquals("Fizz", FizzBuzz.convert(9));
        assertEquals("Fizz", FizzBuzz.convert(12));
        assertEquals("Fizz", FizzBuzz.convert(99));
    }
}
