package org.example;

import java.util.ArrayList;

public class Factorizer {

    public ArrayList<Integer> primeFactors(int n) {
        ArrayList<Integer> factors = new ArrayList<Integer>();

        if (n <= 1) {
            return factors;
        }

        int divisor = 2;
        while (n > 1) {
            if (n % divisor == 0) {
                factors.add(divisor);
                n = n / divisor;
            } else {
                divisor = divisor + 1;
            }
        }
        return factors;
    }

    public boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        ArrayList<Integer> factors = primeFactors(n);
        return factors.size() == 1;
    }

    public boolean isComposite(int n) {
        if (n <= 1) {
            return false;
        }
        return !isPrime(n);
    }

    public String reduce(int numerator, int denominator) {
        if (denominator == 0) {
            return "undefined";
        }

        ArrayList<Integer> numFactors = primeFactors(Math.abs(numerator));
        ArrayList<Integer> denFactors = primeFactors(Math.abs(denominator));

        
        int gcf = 1;
        for (int i = 0; i < numFactors.size(); i++) {
            int factor = numFactors.get(i);
            
            for (int j = 0; j < denFactors.size(); j++) {
                if (factor == denFactors.get(j)) {
                    gcf = gcf * factor;
                    denFactors.set(j, -1); // just mark as used
                    break;
                }
            }
        }

        int reducedNum = numerator / gcf;
        int reducedDen = denominator / gcf;

        if (reducedDen == 1) {
            return "" + reducedNum;
        } else {
            return reducedNum + "/" + reducedDen;
        }
    }
}