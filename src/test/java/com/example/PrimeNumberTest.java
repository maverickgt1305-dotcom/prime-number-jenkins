package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PrimeNumberTest {

    PrimeNumber obj = new PrimeNumber();

    @Test
    public void testPrimeNumber() {
        assertTrue(obj.isPrime(7));
    }

    @Test
    public void testNotPrimeNumber() {
        assertFalse(obj.isPrime(8));
    }

    @Test
    public void testOne() {
        assertFalse(obj.isPrime(1));
    }

    @Test
    public void testTwo() {
        assertTrue(obj.isPrime(2));
    }
}