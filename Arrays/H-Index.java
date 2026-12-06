/*
Problem: H-Index

Given an array of integers citations where citations[i] is the number of citations a researcher received for their ith paper, return the researcher's h-index.

According to the definition of h-index on Wikipedia: The h-index is defined as the maximum value of h such that the given researcher has published at least h papers that have each been cited at least h times.

Constraints:
- n == citations.length
- 1 <= n <= 5000
- 0 <= citations[i] <= 1000

Source: LeetCode Problem #274
https://leetcode.com

Approaches:

1. Brute Force
   - Idea:
     - Check every possible value of `h` from `n` down to `1`.
     - For each candidate `h`, loop through the entire `citations` array and count how many papers have `citations[i] >= h`.
     - Return the first `h` where `count >= h`.

   - Time Complexity: O(n²)
   - Space Complexity: O(1)

2. Better
   - Idea:
     - Sort the `citations` array in ascending order.
     - Iterate through the sorted array; at index `i`, there are `n - i` papers with at least `citations[i]` citations.
     - Return `n - i` at the first index where `citations[i] >= n - i`.

   - Time Complexity: O(n log n)
   - Space Complexity: O(1) auxiliary space (excluding sorting stack space)

3. Optimized
   - Idea:
     - Use Counting Sort (Bucket Sort) since the h-index cannot exceed `n`.
     - Create a `counts` array of size `n + 1` and cap any citation count greater than `n` at `n`.
     - Scan backwards from `h = n` down to `0`, keeping a running sum of papers.
     - Return the first `h` where the accumulated `papers >= h`.

   - Time Complexity: O(n)
   - Space Complexity: O(n)

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force
class HIndexBrute {

    public int hIndex(int[] citations) {

        int n = citations.length;

        for (int h = n; h >= 1; h--) {
            int count = 0;

            for (int c : citations) {
                if (c >= h) {
                    count++;
                }
            }

            if (count >= h) {
                return h;
            }
        }

        return 0;
    }
}

// Approach 2: Better
class HIndexBetter {

    public int hIndex(int[] citations) {

        Arrays.sort(citations);
        int n = citations.length;

        for (int i = 0; i < n; i++) {
            int papers = n - i;
            if (citations[i] >= papers) {
                return papers;
            }
        }

        return 0;
    }
}

// Approach 3: Optimized
class HIndexOptimized {

    public int hIndex(int[] citations) {

        int n = citations.length;
        int[] counts = new int[n + 1];

        for (int c : citations) {
            counts[Math.min(c, n)]++;
        }

        int papers = 0;
        for (int h = n; h >= 0; h--) {
            papers += counts[h];
            if (papers >= h) {
                return h;
            }
        }

        return 0;
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        int[] citations1 = {3, 0, 6, 1, 5};
        int[] citations2 = {3, 0, 6, 1, 5}; // Copy needed because Approach 2 sorts in-place
        int[] citations3 = {3, 0, 6, 1, 5};

        HIndexBrute brute = new HIndexBrute();
        System.out.println("Brute Force Output: " + brute.hIndex(citations1)); // 3

        HIndexBetter better = new HIndexBetter();
        System.out.println("Better Output: " + better.hIndex(citations2)); // 3

        HIndexOptimized optimized = new HIndexOptimized();
        System.out.println("Optimized Output: " + optimized.hIndex(citations3)); // 3
    }
}
