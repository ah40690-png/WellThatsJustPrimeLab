package org.example;

public class FactorizerApp {
    public static void main(String[] args) {
        Factorizer factorizer = new Factorizer();

        
        System.out.println("Prime factors of 2: " + factorizer.primeFactors(2));
        System.out.println("Prime factors of 15: " + factorizer.primeFactors(15));
        System.out.println("Prime factors of 20: " + factorizer.primeFactors(20));
        System.out.println("Prime factors of 25: " + factorizer.primeFactors(25));

        
        System.out.println("Is 7 prime? " + factorizer.isPrime(7));
        System.out.println("Is 21 prime? " + factorizer.isPrime(21));

        
        System.out.println("Is 21 composite? " + factorizer.isComposite(21));
        System.out.println("Is 7 composite? " + factorizer.isComposite(7));

        
        System.out.println("Reduce 8/12: " + factorizer.reduce(8, 12));
        System.out.println("Reduce 12/12: " + factorizer.reduce(12, 12));
        System.out.println("Reduce 12/37: " + factorizer.reduce(12, 37));
    }
}
