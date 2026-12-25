/*
Problem: Longest Palindromic Substring

Given a string s, return the longest palindromic substring in s.

Source: LeetCode Problem #5
https://leetcode.com

Approaches:

1. Brute Force
   - Idea:
     - Generate all possible substrings using two nested loops (i, j).
     - Check each substring for palindrome property using two pointers.
     - Track and update the longest palindromic substring found.

   - Time Complexity: O(n³)
   - Space Complexity: O(1) auxiliary space

2. Better (Dynamic Programming)
   - Idea:
     - Use a 2D boolean table dp[i][j] where dp[i][j] is true if substring s[i..j] is a palindrome.
     - A substring s[i..j] is a palindrome if s.charAt(i) == s.charAt(j) and (j - i <= 2 or dp[i + 1][j - 1] is true).
     - Fill the table by expanding substring lengths from 1 to n and track the longest bounds.

   - Time Complexity: O(n²)
   - Space Complexity: O(n²)

3. Optimized (Expand Around Center)
   - Idea:
     - Every palindrome mirrors around its center.
     - There are 2n - 1 possible centers (n single-character centers for odd lengths and n - 1 two-character centers for even lengths).
     - Expand outward from each center while characters match and update the start and maxLen of the longest palindrome.

   - Time Complexity: O(n²)
   - Space Complexity: O(1) auxiliary space

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force
class LongestPalindromeBrute {

    public String longestPalindrome(String s) {

        int n = s.length();
        if (n <= 1) {
            return s;
        }

        int start = 0;
        int maxLen = 1;

        for (int i = 0; i < n; i++) {
            for (int j = i + maxLen; j < n; j++) {

                if (isPalindrome(s, i, j)) {
                    maxLen = j - i + 1;
                    start = i;
                }
            }
        }

        return s.substring(start, start + maxLen);
    }

    private boolean isPalindrome(String s, int left, int right) {

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}

// Approach 2: Better (Dynamic Programming)
class LongestPalindromeBetter {

    public String longestPalindrome(String s) {

        int n = s.length();
        if (n <= 1) {
            return s;
        }

        boolean[][] dp = new boolean[n][n];
        int start = 0;
        int maxLen = 1;

        for (int i = 0; i < n; i++) {
            dp[i][i] = true;
        }

        for (int len = 2; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {

                int j = i + len - 1;

                if (s.charAt(i) == s.charAt(j)) {
                    if (len == 2 || dp[i + 1][j - 1]) {
                        dp[i][j] = true;

                        if (len > maxLen) {
                            maxLen = len;
                            start = i;
                        }
                    }
                }
            }
        }

        return s.substring(start, start + maxLen);
    }
}

// Approach 3: Optimized (Expand Around Center)
class LongestPalindromeOptimized {

    public String longestPalindrome(String s) {

        int n = s.length();
        if (n <= 1) {
            return s;
        }

        int start = 0;
        int maxLen = 1;

        for (int i = 0; i < n; i++) {

            int oddLen = expandAroundCenter(s, i, i);
            int evenLen = expandAroundCenter(s, i, i + 1);
            int currMax = Math.max(oddLen, evenLen);

            if (currMax > maxLen) {
                maxLen = currMax;
                start = i - (currMax - 1) / 2;
            }
        }

        return s.substring(start, start + maxLen);
    }

    private int expandAroundCenter(String s, int left, int right) {

        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }

        return right - left - 1;
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        String s = "babad";

        LongestPalindromeBrute brute = new LongestPalindromeBrute();
        System.out.println("Brute Force Output: " + brute.longestPalindrome(s)); // "bab"

        LongestPalindromeBetter better = new LongestPalindromeBetter();
        System.out.println("Better Output: " + better.longestPalindrome(s)); // "bab"

        LongestPalindromeOptimized optimized = new LongestPalindromeOptimized();
        System.out.println("Optimized Output: " + optimized.longestPalindrome(s)); // "bab"
    }
}
