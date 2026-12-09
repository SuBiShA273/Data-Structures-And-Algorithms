/*
Problem: Find Missing and Repeated Values

You are given a 0-indexed 2D integer matrix grid of size n * n with values in the range [1, n^2].
Each integer appears exactly once except 'a' which appears twice and 'b' which is missing.

Return a 0-indexed integer array ans of size 2 where:
- ans[0] equals to a (the repeating number)
- ans[1] equals to b (the missing number)

Source: LeetCode Problem #2965
https://leetcode.com/problems/find-missing-and-repeated-values/

Approaches:

1. Brute Force
   - Idea:
     - Iterate through every expected number from 1 to n².
     - For each number, traverse the entire n x n matrix to count its occurrences.
     - If count == 2, mark as repeating; if count == 0, mark as missing.

   - Time Complexity: O(n⁴)
   - Space Complexity: O(1)

2. Better (Hashing / Frequency Array)
   - Idea:
     - Create a frequency array (or HashMap) of size n² + 1.
     - Traverse the matrix once and record the frequency of each element.
     - Iterate from 1 to n² in the frequency array to find which number has count 2 and count 0.

   - Time Complexity: O(n²)
   - Space Complexity: O(n²)

3. Optimized (Math / Sum & Sum of Squares)
   - Idea:
     - Let N = n². Calculate expected sum S = N*(N+1)/2 and expected square sum S2 = N*(N+1)*(2N+1)/6.
     - Traverse the matrix to compute actual sum (actS) and actual square sum (actS2).
     - Derive two equations:
       1) actS - S = a - b
       2) actS2 - S2 = a² - b² = (a - b)(a + b)
     - Solve for 'a' and 'b' using simple algebra (use `long` to prevent integer overflow).

   - Time Complexity: O(n²)
   - Space Complexity: O(1) auxiliary space

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force
class FindMissingRepeatedBrute {

    public int[] findMissingAndRepeatedValues(int[][] grid) {

        int n = grid.length;
        int total = n * n;
        int repeating = -1;
        int missing = -1;

        for (int num = 1; num <= total; num++) {
            int count = 0;

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (grid[i][j] == num) {
                        count++;
                    }
                }
            }

            if (count == 2) {
                repeating = num;
            } else if (count == 0) {
                missing = num;
            }

            if (repeating != -1 && missing != -1) {
                break;
            }
        }

        return new int[]{repeating, missing};
    }
}

// Approach 2: Better (Frequency Array)
class FindMissingRepeatedBetter {

    public int[] findMissingAndRepeatedValues(int[][] grid) {

        int n = grid.length;
        int total = n * n;
        int[] freq = new int[total + 1];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                freq[grid[i][j]]++;
            }
        }

        int repeating = -1;
        int missing = -1;

        for (int num = 1; num <= total; num++) {
            if (freq[num] == 2) {
                repeating = num;
            } else if (freq[num] == 0) {
                missing = num;
            }
        }

        return new int[]{repeating, missing};
    }
}

// Approach 3: Optimized (Mathematical Equations)
class FindMissingRepeatedOptimized {

    public int[] findMissingAndRepeatedValues(int[][] grid) {

        long n = grid.length;
        long total = n * n;

        long expectedSum = (total * (total + 1)) / 2;
        long expectedSqSum = (total * (total + 1) * (2 * total + 1)) / 6;

        long actualSum = 0;
        long actualSqSum = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                long val = grid[i][j];
                actualSum += val;
                actualSqSum += val * val;
            }
        }

        // diff1 = a - b
        long diff1 = actualSum - expectedSum;

        // diff2 = a^2 - b^2 = (a - b)(a + b)
        long diff2 = actualSqSum - expectedSqSum;

        // sumAB = a + b
        long sumAB = diff2 / diff1;

        int repeating = (int) ((diff1 + sumAB) / 2);
        int missing = (int) (sumAB - repeating);

        return new int[]{repeating, missing};
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        int[][] grid = {
            {9, 1, 7},
            {8, 9, 2},
            {3, 4, 6}
        };

        FindMissingRepeatedBrute brute = new FindMissingRepeatedBrute();
        System.out.println("Brute Force Output: " + Arrays.toString(brute.findMissingAndRepeatedValues(grid))); // [9, 5]

        FindMissingRepeatedBetter better = new FindMissingRepeatedBetter();
        System.out.println("Better Output: " + Arrays.toString(better.findMissingAndRepeatedValues(grid))); // [9, 5]

        FindMissingRepeatedOptimized optimized = new FindMissingRepeatedOptimized();
        System.out.println("Optimized Output: " + Arrays.toString(optimized.findMissingAndRepeatedValues(grid))); // [9, 5]
    }
}
