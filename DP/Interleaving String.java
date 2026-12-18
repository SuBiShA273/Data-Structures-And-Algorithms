/*
Problem: Interleaving String

Given strings s1, s2, and s3, find whether s3 is formed
by an interleaving of s1 and s2.

An interleaving of two strings s and t is a configuration
where s and t are divided into non-empty substrings such that:
- s = s_1 + s_2 + ... + s_n
- t = t_1 + t_2 + ... + t_m
- |n - m| <= 1
- The interleaving is s_1 + t_1 + s_2 + t_2 + ... or t_1 + s_1 + t_2 + s_2 + ...

Source: LeetCode Problem #97
https://leetcode.com

Approaches:

1. Brute Force (Recursion)
   - Idea:
     - Use two pointers i (for s1) and j (for s2).
     - The current index in s3 is always (i + j).
     - If s1[i] matches s3[i + j], recurse with (i + 1, j).
     - If s2[j] matches s3[i + j], recurse with (i, j + 1).
     - Return true if either path reaches the end of all strings.

   - Time Complexity: O(2^(m + n))
   - Space Complexity: O(m + n) (Recursion stack)

2. Better (Memoization / Top-Down DP)
   - Idea:
     - Cache overlapping subproblems (i, j) in a 2D Boolean array.
     - Before computing, check if dp[i][j] is already solved.

   - Time Complexity: O(m * n)
   - Space Complexity: O(m * n) + O(m + n) (DP table + recursion stack)

3. Optimized (Tabulation / Bottom-Up DP)
   - Idea:
     - Create a 2D boolean table dp[m + 1][n + 1] where dp[i][j]
       represents whether s1[0..i-1] and s2[0..j-1] interleave
       to form s3[0..i+j-1].
     - Fill base cases (empty s1 or empty s2) and transition
       using top (dp[i - 1][j]) and left (dp[i][j - 1]) states.

   - Time Complexity: O(m * n)
   - Space Complexity: O(m * n)

4. Space Optimized (1D DP)
   - Idea:
     - Since dp[i][j] only depends on the current row (left)
       and the previous row (top), reduce the 2D table to a
       single 1D array of size (n + 1).

   - Time Complexity: O(m * n)
   - Space Complexity: O(n)

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force (Recursion)
class InterleavingStringRecursion {

    public boolean isInterleave(String s1, String s2, String s3) {
        if (s1.length() + s2.length() != s3.length()) {
            return false;
        }
        return solve(0, 0, s1, s2, s3);
    }

    private boolean solve(int i, int j, String s1, String s2, String s3) {
        if (i == s1.length() && j == s2.length()) {
            return true;
        }

        boolean valid = false;

        if (i < s1.length() && s1.charAt(i) == s3.charAt(i + j)) {
            valid = solve(i + 1, j, s1, s2, s3);
        }

        if (!valid && j < s2.length() && s2.charAt(j) == s3.charAt(i + j)) {
            valid = solve(i, j + 1, s1, s2, s3);
        }

        return valid;
    }
}

// Approach 2: Better (Memoization)
class InterleavingStringMemoization {

    public boolean isInterleave(String s1, String s2, String s3) {
        if (s1.length() + s2.length() != s3.length()) {
            return false;
        }
        Boolean[][] dp = new Boolean[s1.length() + 1][s2.length() + 1];
        return solve(0, 0, s1, s2, s3, dp);
    }

    private boolean solve(int i, int j, String s1, String s2, String s3, Boolean[][] dp) {
        if (i == s1.length() && j == s2.length()) {
            return true;
        }

        if (dp[i][j] != null) {
            return dp[i][j];
        }

        boolean valid = false;

        if (i < s1.length() && s1.charAt(i) == s3.charAt(i + j)) {
            valid = solve(i + 1, j, s1, s2, s3, dp);
        }

        if (!valid && j < s2.length() && s2.charAt(j) == s3.charAt(i + j)) {
            valid = solve(i, j + 1, s1, s2, s3, dp);
        }

        return dp[i][j] = valid;
    }
}

// Approach 3: Optimized (Tabulation)
class InterleavingStringTabulation {

    public boolean isInterleave(String s1, String s2, String s3) {
        int m = s1.length();
        int n = s2.length();

        if (m + n != s3.length()) {
            return false;
        }

        boolean[][] dp = new boolean[m + 1][n + 1];
        dp[0][0] = true;

        // First column: using only s1
        for (int i = 1; i <= m; i++) {
            dp[i][0] = dp[i - 1][0] && (s1.charAt(i - 1) == s3.charAt(i - 1));
        }

        // First row: using only s2
        for (int j = 1; j <= n; j++) {
            dp[0][j] = dp[0][j - 1] && (s2.charAt(j - 1) == s3.charAt(j - 1));
        }

        // Fill rest of the DP table
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                boolean takeS1 = dp[i - 1][j] && (s1.charAt(i - 1) == s3.charAt(i + j - 1));
                boolean takeS2 = dp[i][j - 1] && (s2.charAt(j - 1) == s3.charAt(i + j - 1));
                dp[i][j] = takeS1 || takeS2;
            }
        }

        return dp[m][n];
    }
}

// Approach 4: Space Optimized (1D DP)
class InterleavingStringSpaceOptimized {

    public boolean isInterleave(String s1, String s2, String s3) {
        int m = s1.length();
        int n = s2.length();

        if (m + n != s3.length()) {
            return false;
        }

        // Ensure s2 is the shorter string to minimize space to O(min(m, n))
        if (n > m) {
            return isInterleave(s2, s1, s3);
        }

        boolean[] dp = new boolean[n + 1];
        dp[0] = true;

        // Initialize first row (using only s2)
        for (int j = 1; j <= n; j++) {
            dp[j] = dp[j - 1] && (s2.charAt(j - 1) == s3.charAt(j - 1));
        }

        // Update row by row
        for (int i = 1; i <= m; i++) {
            dp[0] = dp[0] && (s1.charAt(i - 1) == s3.charAt(i - 1));

            for (int j = 1; j <= n; j++) {
                boolean takeS1 = dp[j] && (s1.charAt(i - 1) == s3.charAt(i + j - 1));
                boolean takeS2 = dp[j - 1] && (s2.charAt(j - 1) == s3.charAt(i + j - 1));
                dp[j] = takeS1 || takeS2;
            }
        }

        return dp[n];
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        String s1 = "aabcc";
        String s2 = "dbbca";
        String s3 = "aadbbcbcac";

        InterleavingStringRecursion recursion = new InterleavingStringRecursion();
        System.out.println("Recursion Output: " + recursion.isInterleave(s1, s2, s3)); // true

        InterleavingStringMemoization memo = new InterleavingStringMemoization();
        System.out.println("Memoization Output: " + memo.isInterleave(s1, s2, s3)); // true

        InterleavingStringTabulation tabulation = new InterleavingStringTabulation();
        System.out.println("Tabulation Output: " + tabulation.isInterleave(s1, s2, s3)); // true

        InterleavingStringSpaceOptimized spaceOpt = new InterleavingStringSpaceOptimized();
        System.out.println("Space Optimized Output: " + spaceOpt.isInterleave(s1, s2, s3)); // true
    }
}
