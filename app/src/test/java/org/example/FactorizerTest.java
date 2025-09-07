package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.Arrays;

class FactorizerTest {

    @Test
    void testPrimeFactorsSmallNumbers() {
        Factorizer factorizer = new Factorizer();
        assertEquals(new ArrayList<Integer>(), factorizer.primeFactors(0));
        assertEquals(new ArrayList<Integer>(), factorizer.primeFactors(1));
        assertEquals(Arrays.asList(2), factorizer.primeFactors(2));
        assertEquals(Arrays.asList(3, 5), factorizer.primeFactors(15));
    }

    @Test
    void testIsPrime() {
        Factorizer factorizer = new Factorizer();
        assertTrue(factorizer.isPrime(7));
        assertFalse(factorizer.isPrime(21));
        assertFalse(factorizer.isPrime(1));
    }

    @Test
    void testIsComposite() {
        Factorizer factorizer = new Factorizer();
        assertTrue(factorizer.isComposite(21));
        assertFalse(factorizer.isComposite(7));
        assertFalse(factorizer.isComposite(1));
    }

    @Test
    void testReduce() {
        Factorizer factorizer = new Factorizer();
        assertEquals("2/3", factorizer.reduce(8, 12));
        assertEquals("1", factorizer.reduce(12, 12));
        assertEquals("12/37", factorizer.reduce(12, 37));
    }
}