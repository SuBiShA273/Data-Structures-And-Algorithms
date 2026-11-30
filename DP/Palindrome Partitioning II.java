/*
Problem: Palindrome Partitioning II

Given a string s, partition s such that every substring of the partition
is a palindrome.

Return the minimum cuts needed for a palindrome partitioning of s.

Source: LeetCode Problem #132
https://leetcode.com

Approaches:

1. Recursion
   - Idea:
     - Start at index i and try every possible end index j from i to n - 1.
     - If substring s[i..j] is a palindrome, make 1 cut and recursively solve for j + 1.
     - Subtract 1 at the end because k palindromic pieces require k - 1 cuts.

   - Time Complexity: O(n * 2^n)
   - Space Complexity: O(n)

2. Memoization
   - Idea:
     - Store results in a 1D DP array: dp[i] representing minimum partitions from i to n - 1.
     - Avoid recalculating overlapping subproblems.

   - Time Complexity: O(n^3)
   - Space Complexity: O(n) + O(n) -> O(n)

3. Tabulation
   - Idea:
     - Build the 1D DP table bottom-up from index n - 1 down to 0.
     - Base case: dp[n] = 0.

   - Time Complexity: O(n^3)
   - Space Complexity: O(n)

4. Optimal DP (Precomputed Palindrome Table)
   - Idea:
     - Eliminate the O(n) palindrome check inside the loop using a 2D boolean table isPal[i][j].
     - s[i..j] is a palindrome if s[i] == s[j] and (j - i <= 2 or isPal[i + 1][j - 1] is true).

   - Time Complexity: O(n^2)
   - Space Complexity: O(n^2)
*/

import java.util.*;

// Approach 1: Recursion
class PalindromePartitioningRecursion {

    public int minCut(String s) {
        return helper(0, s) - 1;
    }

    private int helper(int i, String s) {
        if (i == s.length()) {
            return 0;
        }

        int mini = (int) 1e9;
        for (int j = i; j < s.length(); j++) {
            if (isPalindrome(i, j, s)) {
                int cost = 1 + helper(j + 1, s);
                mini = Math.min(mini, cost);
            }
        }
        return mini;
    }

    private boolean isPalindrome(int st, int e, String s) {
        while (st < e) {
            if (s.charAt(st) != s.charAt(e)) {
                return false;
            }
            st++;
            e--;
        }
        return true;
    }
}

// Approach 2: Memoization
class PalindromePartitioningMemoization {

    public int minCut(String s) {
        int n = s.length();
        Integer[] dp = new Integer[n];
        return helper(0, s, dp) - 1;
    }

    private int helper(int i, String s, Integer[] dp) {
        if (i == s.length()) {
            return 0;
        }

        if (dp[i] != null) {
            return dp[i];
        }

        int mini = (int) 1e9;
        for (int j = i; j < s.length(); j++) {
            if (isPalindrome(i, j, s)) {
                int cost = 1 + helper(j + 1, s, dp);
                mini = Math.min(mini, cost);
            }
        }
        return dp[i] = mini;
    }

    private boolean isPalindrome(int st, int e, String s) {
        while (st < e) {
            if (s.charAt(st) != s.charAt(e)) {
                return false;
            }
            st++;
            e--;
        }
        return true;
    }
}

// Approach 3: Tabulation
class PalindromePartitioningTabulation {

    public int minCut(String s) {
        int n = s.length();
        int[] dp = new int[n + 1];

        // Base case: dp[n] = 0 is already initialized in Java

        for (int i = n - 1; i >= 0; i--) {
            int mini = (int) 1e9;
            for (int j = i; j < n; j++) {
                if (isPalindrome(i, j, s)) {
                    int cost = 1 + dp[j + 1];
                    mini = Math.min(mini, cost);
                }
            }
            dp[i] = mini;
        }

        return dp[0] - 1;
    }

    private boolean isPalindrome(int st, int e, String s) {
        while (st < e) {
            if (s.charAt(st) != s.charAt(e)) {
                return false;
            }
            st++;
            e--;
        }
        return true;
    }
}

// Approach 4: Optimal DP (Precomputed Palindrome Table)
class PalindromePartitioningOptimal {

    public int minCut(String s) {
        int n = s.length();
        boolean[][] isPal = new boolean[n][n];
        int[] dp = new int[n + 1];

        for (int i = n - 1; i >= 0; i--) {
            int mini = (int) 1e9;
            for (int j = i; j < n; j++) {
                if (s.charAt(i) == s.charAt(j) && (j - i <= 2 || isPal[i + 1][j - 1])) {
                    isPal[i][j] = true;
                    int cost = 1 + dp[j + 1];
                    mini = Math.min(mini, cost);
                }
            }
            dp[i] = mini;
        }

        return dp[0] - 1;
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        String s = "aab";

        PalindromePartitioningRecursion rec = new PalindromePartitioningRecursion();
        System.out.println("Recursion Output: " + rec.minCut(s)); // 1

        PalindromePartitioningMemoization memo = new PalindromePartitioningMemoization();
        System.out.println("Memoization Output: " + memo.minCut(s)); // 1

        PalindromePartitioningTabulation tab = new PalindromePartitioningTabulation();
        System.out.println("Tabulation Output: " + tab.minCut(s)); // 1

        PalindromePartitioningOptimal opt = new PalindromePartitioningOptimal();
        System.out.println("Optimal DP Output: " + opt.minCut(s)); // 1
    }
}
