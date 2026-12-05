package com.kku.se.fizzbuzz;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FizzBuzzTest {

    @Test
    void shouldReturnNumberAsStringForRegularNumbers() {
        assertEquals("1", FizzBuzz.convert(1));
        assertEquals("2", FizzBuzz.convert(2));
        assertEquals("4", FizzBuzz.convert(4));
    }

    // TODO (Sikarin_2925): Add unit tests for multiples of 3 and 5 ("FizzBuzz")

    // TODO (Thankhun_3010): Add unit tests for multiples of 3 ("Fizz")

    @Test
    void shouldReturnBuzzForMultiplesOfFive() {
        assertEquals("Buzz", FizzBuzz.convert(5));
        assertEquals("Buzz", FizzBuzz.convert(10));
        assertEquals("Buzz", FizzBuzz.convert(20));
        assertEquals("Buzz", FizzBuzz.convert(25));
        assertEquals("Buzz", FizzBuzz.convert(100));
    }
}
