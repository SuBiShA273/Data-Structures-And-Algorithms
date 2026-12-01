/*
Problem: Partition Array for Maximum Sum

Given an integer array arr, partition the array into (contiguous) subarrays
of length at most k. After partitioning, each subarray has their values
changed to become the maximum value of that subarray.

Return the largest sum of the given array after partitioning.

Source: LeetCode Problem #1043
https://leetcode.com

Approaches:

1. Brute Force (Recursion)
   - Idea:
     - From the current index i, try all possible subarray partitions
       of length 1 up to k.
     - Track the maximum element in the current subarray.
     - Recursively solve for the remaining array from j + 1.

   - Time Complexity: O(k^n)
   - Space Complexity: O(n) (Recursion stack space)

2. Better (Top-Down DP / Memoization)
   - Idea:
     - Store the results of overlapping subproblems in a dp array.
     - Before computing the result for index i, check if dp[i] is already calculated.

   - Time Complexity: O(n * k)
   - Space Complexity: O(n) (DP array + Recursion stack space)

3. Optimized (Bottom-Up DP / Tabulation)
   - Idea:
     - Eliminate recursion stack overhead by building the dp array iteratively
       from the end of the array (n - 1) down to 0.
     - For each index i, look ahead up to k elements to find the best partition.
     - Note: Space can be further reduced to O(k) using a circular array (modulo).

   - Time Complexity: O(n * k)
   - Space Complexity: O(n) (or O(k) with modulo optimization)

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force (Recursion)
class PartitionArrayBrute {

    public int maxSumAfterPartitioning(int[] arr, int k) {
        return solve(0, arr, k);
    }

    private int solve(int i, int[] arr, int k) {
        int n = arr.length;
        if (i == n) {
            return 0;
        }

        int maxVal = 0;
        int maxSum = 0;

        for (int j = i; j < Math.min(n, i + k); j++) {
            maxVal = Math.max(maxVal, arr[j]);
            int currentSum = (j - i + 1) * maxVal + solve(j + 1, arr, k);
            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }
}

// Approach 2: Better (Memoization)
class PartitionArrayBetter {

    public int maxSumAfterPartitioning(int[] arr, int k) {
        int[] dp = new int[arr.length];
        Arrays.fill(dp, -1);
        return solve(0, arr, k, dp);
    }

    private int solve(int i, int[] arr, int k, int[] dp) {
        int n = arr.length;
        if (i == n) {
            return 0;
        }

        if (dp[i] != -1) {
            return dp[i];
        }

        int maxVal = 0;
        int maxSum = 0;

        for (int j = i; j < Math.min(n, i + k); j++) {
            maxVal = Math.max(maxVal, arr[j]);
            int currentSum = (j - i + 1) * maxVal + solve(j + 1, arr, k, dp);
            maxSum = Math.max(maxSum, currentSum);
        }

        return dp[i] = maxSum;
    }
}

// Approach 3: Optimized (Bottom-Up Tabulation)
class PartitionArrayOptimized {

    public int maxSumAfterPartitioning(int[] arr, int k) {
        int n = arr.length;
        int[] dp = new int[n + 1];

        for (int i = n - 1; i >= 0; i--) {
            int maxVal = 0;
            int maxSum = 0;

            for (int j = i; j < Math.min(n, i + k); j++) {
                maxVal = Math.max(maxVal, arr[j]);
                int currentSum = (j - i + 1) * maxVal + dp[j + 1];
                maxSum = Math.max(maxSum, currentSum);
            }

            dp[i] = maxSum;
        }

        return dp[0];
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        int[] arr = {1, 15, 7, 9, 2, 5, 10};
        int k = 3;

        PartitionArrayBrute brute = new PartitionArrayBrute();
        System.out.println("Brute Force Output: " + brute.maxSumAfterPartitioning(arr, k)); // 84

        PartitionArrayBetter better = new PartitionArrayBetter();
        System.out.println("Better Output: " + better.maxSumAfterPartitioning(arr, k)); // 84

        PartitionArrayOptimized optimized = new PartitionArrayOptimized();
        System.out.println("Optimized Output: " + optimized.maxSumAfterPartitioning(arr, k)); // 84
    }
}
