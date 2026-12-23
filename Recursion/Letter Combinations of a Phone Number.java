/*
Problem: Letter Combinations of a Phone Number

Given a string containing digits from 2-9 inclusive,
return all possible letter combinations that the number could represent.
Return the answer in any order.

Source: LeetCode Problem #17
https://leetcode.com

Approaches:

1. Iterative BFS / Queue Expansion
   - Idea:
     - Start with a queue containing an empty string "".
     - For each digit in the input, pop all existing partial strings from the queue,
       append each mapped letter for the current digit, and push the new strings back.
     - After processing all digits, the queue holds all complete combinations.

   - Time Complexity: O(n * 4^n)
   - Space Complexity: O(n * 4^n) (queue holds all intermediate/final strings)

2. Better (DFS Recursion with Immutable String Concatenation)
   - Idea:
     - Use depth-first recursion to explore one letter per digit index.
     - Pass `cur + ch` down the recursive calls so no explicit backtracking/undo is needed.
     - Creates a new immutable String object on every recursive branch.

   - Time Complexity: O(n * 4^n)
   - Space Complexity: O(n^2) (O(n) recursion stack + O(n) string copies per frame)

3. Optimized (Backtracking with Mutable StringBuilder)
   - Idea:
     - Maintain a single mutable StringBuilder across all recursive calls.
     - Append a letter for the current digit index, recurse to `ind + 1`,
       and delete the last character upon returning (choose -> explore -> unchoose).
     - Eliminates intermediate String allocations during traversal.

   - Time Complexity: O(n * 4^n)
   - Space Complexity: O(n) (recursion call stack + StringBuilder buffer)

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Iterative BFS / Queue Expansion
class LetterCombinationsBFS {

    private static final String[] KEYS = {
        "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
    };

    public List<String> letterCombinations(String digits) {

        LinkedList<String> queue = new LinkedList<>();
        if (digits == null || digits.isEmpty()) {
            return queue;
        }

        queue.add("");

        for (int i = 0; i < digits.length(); i++) {
            String letters = KEYS[digits.charAt(i) - '0'];
            int size = queue.size();

            for (int s = 0; s < size; s++) {
                String prefix = queue.poll();
                for (int j = 0; j < letters.length(); j++) {
                    queue.add(prefix + letters.charAt(j));
                }
            }
        }

        return queue;
    }
}

// Approach 2: Better (DFS Recursion with Immutable Strings)
class LetterCombinationsRecursive {

    private static final String[] KEYS = {
        "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
    };

    public List<String> letterCombinations(String digits) {

        List<String> res = new ArrayList<>();
        if (digits == null || digits.isEmpty()) {
            return res;
        }

        solve(0, digits, "", res);
        return res;
    }

    private void solve(int ind, String digits, String cur, List<String> res) {

        if (ind == digits.length()) {
            res.add(cur);
            return;
        }

        String letters = KEYS[digits.charAt(ind) - '0'];

        for (int j = 0; j < letters.length(); j++) {
            solve(ind + 1, digits, cur + letters.charAt(j), res);
        }
    }
}

// Approach 3: Optimized (Backtracking with Mutable StringBuilder)
class LetterCombinationsOptimized {

    private static final String[] KEYS = {
        "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
    };

    public List<String> letterCombinations(String digits) {

        List<String> res = new ArrayList<>();
        if (digits == null || digits.isEmpty()) {
            return res;
        }

        solve(0, digits, new StringBuilder(), res);
        return res;
    }

    private void solve(int ind, String digits, StringBuilder cur, List<String> res) {

        if (ind == digits.length()) {
            res.add(cur.toString());
            return;
        }

        String letters = KEYS[digits.charAt(ind) - '0'];

        for (int j = 0; j < letters.length(); j++) {
            cur.append(letters.charAt(j));
            solve(ind + 1, digits, cur, res);
            cur.deleteCharAt(cur.length() - 1);
        }
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        String digits = "23";

        LetterCombinationsBFS bfs = new LetterCombinationsBFS();
        System.out.println("BFS Output: " + bfs.letterCombinations(digits));
        // [ad, ae, af, bd, be, bf, cd, ce, cf]

        LetterCombinationsRecursive recursive = new LetterCombinationsRecursive();
        System.out.println("Recursive String Output: " + recursive.letterCombinations(digits));
        // [ad, ae, af, bd, be, bf, cd, ce, cf]

        LetterCombinationsOptimized optimized = new LetterCombinationsOptimized();
        System.out.println("Optimized Backtracking Output: " + optimized.letterCombinations(digits));
        // [ad, ae, af, bd, be, bf, cd, ce, cf]
    }
}
