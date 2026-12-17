/*
Problem: Combinations

Given two integers n and k,
return all possible combinations of k numbers
chosen from the range [1, n].

You may return the answer in any order.

Source: LeetCode Problem #77
https://leetcode.com

Approaches:

1. Brute Force (Pick / Not-Pick Recursion without Pruning)
   - Idea:
     - For every number i from 1 to n, decide whether to pick i or skip i.
     - Explore all 2^n subsets and save those of size k.

   - Time Complexity: O(n * 2^n)
   - Space Complexity: O(n) (recursion call stack)

2. Better (Pick / Not-Pick Recursion with Pruning)
   - Idea:
     - Use the same binary pick / not-pick recursion.
     - Stop early if the remaining numbers (n - i + 1) are fewer
       than the elements still needed (k - cur.size()).

   - Time Complexity: O(k * C(n, k))
   - Space Complexity: O(n) (recursion call stack)

3. Optimized (Loop Backtracking with Pruning)
   - Idea:
     - Loop from current index i up to n - (k - cur.size()) + 1.
     - Pick each valid candidate, recurse for the next slot, and backtrack.
     - Guarantees every branch reaches a valid combination of size k
       with shallow recursion depth.

   - Time Complexity: O(k * C(n, k))
   - Space Complexity: O(k) (recursion call stack)

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force (Pick / Not-Pick without Pruning)
class CombinationsBrute {

    public List<List<Integer>> combine(int n, int k) {

        List<List<Integer>> res = new ArrayList<>();
        solve(1, n, k, new ArrayList<>(), res);
        return res;
    }

    private void solve(int i, int n, int k, List<Integer> cur, List<List<Integer>> res) {

        if (cur.size() == k) {
            res.add(new ArrayList<>(cur));
            return;
        }

        if (i > n) {
            return;
        }

        // Pick current number i
        cur.add(i);
        solve(i + 1, n, k, cur, res);
        cur.remove(cur.size() - 1);

        // Not pick current number i
        solve(i + 1, n, k, cur, res);
    }
}

// Approach 2: Better (Pick / Not-Pick with Pruning)
class CombinationsBetter {

    public List<List<Integer>> combine(int n, int k) {

        List<List<Integer>> res = new ArrayList<>();
        solve(1, n, k, new ArrayList<>(), res);
        return res;
    }

    private void solve(int i, int n, int k, List<Integer> cur, List<List<Integer>> res) {

        if (cur.size() == k) {
            res.add(new ArrayList<>(cur));
            return;
        }

        // Prune branches that do not have enough remaining numbers to reach size k
        if (i > n || (n - i + 1) < (k - cur.size())) {
            return;
        }

        // Pick current number i
        cur.add(i);
        solve(i + 1, n, k, cur, res);
        cur.remove(cur.size() - 1);

        // Not pick current number i
        solve(i + 1, n, k, cur, res);
    }
}

// Approach 3: Optimized (Loop Backtracking with Pruning)
class CombinationsOptimized {

    public List<List<Integer>> combine(int n, int k) {

        List<List<Integer>> res = new ArrayList<>();
        solve(1, n, k, new ArrayList<>(), res);
        return res;
    }

    private void solve(int i, int n, int k, List<Integer> cur, List<List<Integer>> res) {

        if (cur.size() == k) {
            res.add(new ArrayList<>(cur));
            return;
        }

        int needed = k - cur.size();

        for (int j = i; j <= n - needed + 1; j++) {
            cur.add(j);
            solve(j + 1, n, k, cur, res);
            cur.remove(cur.size() - 1);
        }
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        int n = 4;
        int k = 2;

        CombinationsBrute brute = new CombinationsBrute();
        System.out.println("Brute Force Output: " + brute.combine(n, k)); // [[1, 2], [1, 3], [1, 4], [2, 3], [2, 4], [3, 4]]

        CombinationsBetter better = new CombinationsBetter();
        System.out.println("Better Output: " + better.combine(n, k)); // [[1, 2], [1, 3], [1, 4], [2, 3], [2, 4], [3, 4]]

        CombinationsOptimized optimized = new CombinationsOptimized();
        System.out.println("Optimized Output: " + optimized.combine(n, k)); // [[1, 2], [1, 3], [1, 4], [2, 3], [2, 4], [3, 4]]
    }
}
