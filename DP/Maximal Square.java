/*
Problem: Maximal Square

Given an m x n binary matrix filled with 0's and 1's,
find the largest square containing only 1's
and return its area.

Source: LeetCode Problem #221
https://leetcode.com

Approaches:

1. Recursion (Brute Force)
   - Idea:
     - Treat every cell (r, c) as the top-left corner of a square.
     - Recursively check the largest square starting at right, down, and diagonal neighbors.
     - Current side = 1 + min(right, down, diagonal).
     - Track the maximum side length across all cells.

   - Time Complexity: O(3^(m + n))
   - Space Complexity: O(m + n) (recursion call stack)

2. Memoization (Top-Down DP)
   - Idea:
     - Cache the result of each cell (r, c) in a 2D memo table
       to avoid recomputing overlapping subproblems.

   - Time Complexity: O(m * n)
   - Space Complexity: O(m * n) (memo table + recursion stack)

3. Tabulation (Bottom-Up 2D DP)
   - Idea:
     - Fill a 2D dp table from bottom-right to top-left.
     - dp[i][j] = largest square with top-left corner at (i, j).
     - Use an extra row and column of 0s to avoid boundary checks.

   - Time Complexity: O(m * n)
   - Space Complexity: O(m * n)

4. Space-Optimized DP (1D Array)
   - Idea:
     - Since each row only depends on the row immediately below it,
       compress the 2D table into a 1D array of size m + 1.

   - Time Complexity: O(m * n)
   - Space Complexity: O(m)

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Recursion (Brute Force)
class MaximalSquareRecursion {

    private int maxSide = 0;

    public int maximalSquare(char[][] matrix) {
        maxSide = 0;
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return 0;
        }

        dfs(matrix, 0, 0);
        return maxSide * maxSide;
    }

    private int dfs(char[][] matrix, int r, int c) {
        if (r >= matrix.length || c >= matrix[0].length) {
            return 0;
        }

        int right = dfs(matrix, r, c + 1);
        int down = dfs(matrix, r + 1, c);
        int diag = dfs(matrix, r + 1, c + 1);

        if (matrix[r][c] == '0') {
            return 0;
        }

        int currentSide = 1 + Math.min(right, Math.min(down, diag));
        maxSide = Math.max(maxSide, currentSide);

        return currentSide;
    }
}

// Approach 2: Memoization (Top-Down DP)
class MaximalSquareMemoization {

    private int maxSide = 0;

    public int maximalSquare(char[][] matrix) {
        maxSide = 0;
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return 0;
        }

        int n = matrix.length;
        int m = matrix[0].length;
        Integer[][] memo = new Integer[n][m];

        dfs(matrix, 0, 0, memo);
        return maxSide * maxSide;
    }

    private int dfs(char[][] matrix, int r, int c, Integer[][] memo) {
        if (r >= matrix.length || c >= matrix[0].length) {
            return 0;
        }

        if (memo[r][c] != null) {
            return memo[r][c];
        }

        int right = dfs(matrix, r, c + 1, memo);
        int down = dfs(matrix, r + 1, c, memo);
        int diag = dfs(matrix, r + 1, c + 1, memo);

        if (matrix[r][c] == '0') {
            return memo[r][c] = 0;
        }

        int currentSide = 1 + Math.min(right, Math.min(down, diag));
        maxSide = Math.max(maxSide, currentSide);

        return memo[r][c] = currentSide;
    }
}

// Approach 3: Tabulation (Bottom-Up 2D DP)
class MaximalSquareTabulation {

    public int maximalSquare(char[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return 0;
        }

        int n = matrix.length;
        int m = matrix[0].length;
        int[][] dp = new int[n + 1][m + 1];
        int maxSide = 0;

        for (int i = n - 1; i >= 0; i--) {
            for (int j = m - 1; j >= 0; j--) {
                if (matrix[i][j] == '1') {
                    dp[i][j] = 1 + Math.min(dp[i + 1][j], Math.min(dp[i][j + 1], dp[i + 1][j + 1]));
                    maxSide = Math.max(maxSide, dp[i][j]);
                } else {
                    dp[i][j] = 0;
                }
            }
        }

        return maxSide * maxSide;
    }
}

// Approach 4: Space-Optimized DP (1D Array)
class MaximalSquareOptimized {

    public int maximalSquare(char[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return 0;
        }

        int n = matrix.length;
        int m = matrix[0].length;
        int[] dp = new int[m + 1];
        int maxSide = 0;

        for (int i = n - 1; i >= 0; i--) {
            int[] cur = new int[m + 1];
            for (int j = m - 1; j >= 0; j--) {
                if (matrix[i][j] == '1') {
                    cur[j] = 1 + Math.min(cur[j + 1], Math.min(dp[j], dp[j + 1]));
                    maxSide = Math.max(maxSide, cur[j]);
                } else {
                    cur[j] = 0;
                }
            }
            dp = cur;
        }

        return maxSide * maxSide;
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        char[][] matrix = {
            {'1', '0', '1', '0', '0'},
            {'1', '0', '1', '1', '1'},
            {'1', '1', '1', '1', '1'},
            {'1', '0', '0', '1', '0'}
        };

        MaximalSquareRecursion recursion = new MaximalSquareRecursion();
        System.out.println("Recursion Output: " + recursion.maximalSquare(matrix)); // 4

        MaximalSquareMemoization memoization = new MaximalSquareMemoization();
        System.out.println("Memoization Output: " + memoization.maximalSquare(matrix)); // 4

        MaximalSquareTabulation tabulation = new MaximalSquareTabulation();
        System.out.println("Tabulation Output: " + tabulation.maximalSquare(matrix)); // 4

        MaximalSquareOptimized optimized = new MaximalSquareOptimized();
        System.out.println("Space Optimized Output: " + optimized.maximalSquare(matrix)); // 4
    }
}
