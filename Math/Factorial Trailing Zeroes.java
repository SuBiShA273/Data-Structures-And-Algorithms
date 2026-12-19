/*
Problem: Given an integer n, return the number of trailing zeroes in n!.
- Note that n! = n * (n - 1) * (n - 2) * ... * 3 * 2 * 1.
- Constraint: 0 <= n <= 10^4.

Source: LeetCode Problem #172 → https://leetcode.com

Approaches:
1. Brute Force (BigInteger Factorial)
   - Idea: Compute the exact value of n! using BigInteger.
   - Repeatedly divide by 10 (mod 10 == 0) to count trailing zeroes.
   - Time Complexity: O(n^2 log n) due to BigInteger multiplication and division.
   - Space Complexity: O(n log n) to store the digits of n!.

2. Optimized (Counting Factors of 5)
   - Idea: Trailing zeroes come from pairs of (2, 5), and factors of 5 are always fewer.
   - Count multiples of 5, 25, 125, ... by repeatedly dividing n by 5.
   - Time Complexity: O(log_5(n)).
   - Space Complexity: O(1).
*/

import java.math.BigInteger;
import java.util.*;

// Approach 1: Brute Force (BigInteger Factorial)
class TrailingZeroesBrute {
    public int trailingZeroes(int n) {
        BigInteger fact = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            fact = fact.multiply(BigInteger.valueOf(i));
        }

        int zeroCount = 0;
        while (fact.mod(BigInteger.TEN).equals(BigInteger.ZERO)) {
            zeroCount++;
            fact = fact.divide(BigInteger.TEN);
        }
        return zeroCount;
    }
}

// Approach 2: Optimized (Counting Factors of 5)
class TrailingZeroesOptimized {
    public int trailingZeroes(int n) {
        int count = 0;
        while (n > 0) {
            n /= 5;
            count += n;
        }
        return count;
    }
}

// Driver class
public class Main {
    public static void main(String[] args) {
        int n1 = 3;
        int n2 = 5;
        int n3 = 25;

        // Test Brute Force
        TrailingZeroesBrute brute = new TrailingZeroesBrute();
        System.out.println("Brute Force Result (3): " + brute.trailingZeroes(n1));   // 0
        System.out.println("Brute Force Result (5): " + brute.trailingZeroes(n2));   // 1
        System.out.println("Brute Force Result (25): " + brute.trailingZeroes(n3));  // 6

        // Test Optimized
        TrailingZeroesOptimized optimized = new TrailingZeroesOptimized();
        System.out.println("Optimized Result (3): " + optimized.trailingZeroes(n1));   // 0
        System.out.println("Optimized Result (5): " + optimized.trailingZeroes(n2));   // 1
        System.out.println("Optimized Result (25): " + optimized.trailingZeroes(n3));  // 6
    }
}
