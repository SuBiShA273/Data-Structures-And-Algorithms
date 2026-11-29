/*
Problem: Burst Balloons

You are given n balloons, indexed from 0 to n - 1. Each balloon is painted
with a number on it represented by an array nums. You are asked to burst
all the balloons.

If you burst the ith balloon, you will get nums[i - 1] * nums[i] * nums[i + 1]
coins. If i - 1 or i + 1 goes out of bounds of the array, then treat it as if
there is a balloon with a 1 painted on it.

Return the maximum coins you can collect by bursting the balloons wisely.

Source: LeetCode Problem #312
https://leetcode.com

Approaches:

1. Recursion
   - Idea:
     - Pad the input array with 1 on both ends (size n + 2) to handle out-of-bounds.
     - Think backward: pick index 'ind' in range [i, j] as the LAST balloon to burst.
     - Since 'ind' bursts last, its neighbors are arr[i - 1] and arr[j + 1], leaving
       two independent subproblems: [i, ind - 1] and [ind + 1, j].

   - Time Complexity: Exponential -> O(2^n) / O(n!)
   - Space Complexity: O(n) (recursion stack)

2. Memoization
   - Idea:
     - Store results of subproblem ranges [i, j] in a 2D DP table: dp[i][j].
     - Avoid recalculating overlapping interval subproblems.

   - Time Complexity: O(n^3) (n^2 states * n loop iterations)
   - Space Complexity: O(n^2) + O(n) -> O(n^2)

3. Tabulation
   - Idea:
     - Build the 2D DP table bottom-up by reversing the recursion parameters:
       'i' runs from n down to 1, and 'j' runs from i up to n.
     - Base case: when i > j, profit is 0 (handled by default array initialization).

   - Time Complexity: O(n^3)
   - Space Complexity: O(n^2)

4. Space Optimization Note
   - Unlike linear DP (which depends only on index + 1), Interval DP depends on
     both left subproblems dp[i][ind - 1] (same row, earlier columns) and right
     subproblems dp[ind + 1][j] (later rows, same column). Therefore, O(n^2) space
     cannot be reduced further to O(n) or O(1).
*/

import java.util.*;

// Approach 1: Recursion
class BurstBalloonsRecursion {

    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] arr = new int[n + 2];
        arr[0] = 1;
        arr[n + 1] = 1;

        for (int i = 0; i < n; i++) {
            arr[i + 1] = nums[i];
        }

        return helper(1, n, arr);
    }

    private int helper(int i, int j, int[] arr) {
        if (i > j) {
            return 0;
        }

        int maxi = 0;
        for (int ind = i; ind <= j; ind++) {
            int cost = (arr[i - 1] * arr[ind] * arr[j + 1])
                     + helper(i, ind - 1, arr)
                     + helper(ind + 1, j, arr);
            maxi = Math.max(maxi, cost);
        }

        return maxi;
    }
}

// Approach 2: Memoization
class BurstBalloonsMemoization {

    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] arr = new int[n + 2];
        arr[0] = 1;
        arr[n + 1] = 1;

        for (int i = 0; i < n; i++) {
            arr[i + 1] = nums[i];
        }

        Integer[][] dp = new Integer[n + 1][n + 1];
        return helper(1, n, arr, dp);
    }

    private int helper(int i, int j, int[] arr, Integer[][] dp) {
        if (i > j) {
            return 0;
        }

        if (dp[i][j] != null) {
            return dp[i][j];
        }

        int maxi = 0;
        for (int ind = i; ind <= j; ind++) {
            int cost = (arr[i - 1] * arr[ind] * arr[j + 1])
                     + helper(i, ind - 1, arr, dp)
                     + helper(ind + 1, j, arr, dp);
            maxi = Math.max(maxi, cost);
        }

        return dp[i][j] = maxi;
    }
}

// Approach 3: Tabulation
class BurstBalloonsTabulation {

    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] arr = new int[n + 2];
        arr[0] = 1;
        arr[n + 1] = 1;

        for (int i = 0; i < n; i++) {
            arr[i + 1] = nums[i];
        }

        int[][] dp = new int[n + 2][n + 2];

        // Base cases (i > j) are already 0 in Java default initialization

        for (int i = n; i >= 1; i--) {
            for (int j = i; j <= n; j++) {
                int maxi = 0;
                for (int ind = i; ind <= j; ind++) {
                    int cost = (arr[i - 1] * arr[ind] * arr[j + 1])
                             + dp[i][ind - 1]
                             + dp[ind + 1][j];
                    maxi = Math.max(maxi, cost);
                }
                dp[i][j] = maxi;
            }
        }

        return dp[1][n];
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        int[] nums = {3, 1, 5, 8};

        BurstBalloonsRecursion rec = new BurstBalloonsRecursion();
        System.out.println("Recursion Output: " + rec.maxCoins(nums)); // 167

        BurstBalloonsMemoization memo = new BurstBalloonsMemoization();
        System.out.println("Memoization Output: " + memo.maxCoins(nums)); // 167

        BurstBalloonsTabulation tab = new BurstBalloonsTabulation();
        System.out.println("Tabulation Output: " + tab.maxCoins(nums)); // 167
    }
}
