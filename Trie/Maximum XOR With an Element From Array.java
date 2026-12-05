/*
Problem: Maximum XOR With an Element From Array

You are given an array nums consisting of non-negative integers. You are also given a queries array,
where queries[i] = [xi, mi].

The answer to the ith query is the maximum bitwise XOR value of xi and any element of nums that
does not exceed mi. In other words, the answer is max(nums[j] XOR xi) for all j such that
nums[j] <= mi. If all elements in nums are larger than mi, then the answer is -1.

Return an integer array answer where answer.length == queries.length and answer[i] is the answer
to the ith query.

Source: LeetCode Problem #1707
https://leetcode.com

Approaches:

1. Brute Force
   - Idea:
     - For each query [x, m], iterate through every element in nums.
     - If num <= m, compute num ^ x and track the maximum XOR seen.
     - If no element satisfies num <= m, keep the result as -1.

   - Time Complexity: O(Q * N), where Q is queries.length and N is nums.length
   - Space Complexity: O(1) (excluding output array)

2. Better (Sorting + Binary Search + Bitwise Trie)
   - Idea:
     - Sort nums in ascending order so we can quickly find the upper bound index for mi using Binary Search.
     - For each query, build a Bitwise Trie for the valid prefix of nums (from index 0 up to the upper bound).
     - Query the Trie for xi by greedily picking the opposite bit (1 - bit) from MSB to LSB.
     - Avoids scanning invalid elements, though rebuilding the Trie per query is still expensive.

   - Time Complexity: O(N log N + Q * (log N + N * L)), where L = 30
   - Space Complexity: O(N * L)

3. Optimized (Offline Queries + Sorting + Bitwise Trie)
   - Idea:
     - Store each query along with its original index: [xi, mi, originalIndex].
     - Sort nums in ascending order and sort the offline queries by mi in ascending order.
     - Maintain a single Bitwise Trie and a pointer idx for nums.
     - For each query, insert all nums[idx] <= mi into the Trie before querying for xi.
     - Because queries are sorted by mi, each element of nums is inserted into the Trie at most once.

   - Time Complexity: O(N log N + Q log Q + (N + Q) * L), where L = 30
   - Space Complexity: O(N * L + Q) for Trie nodes and offline query storage

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force
class MaxXORWithElementBrute {

    public int[] maximizeXor(int[] nums, int[][] queries) {

        int q = queries.length;
        int[] ans = new int[q];

        for (int i = 0; i < q; i++) {
            int x = queries[i][0];
            int m = queries[i][1];
            int maxXor = -1;

            for (int num : nums) {
                if (num <= m) {
                    maxXor = Math.max(maxXor, num ^ x);
                }
            }

            ans[i] = maxXor;
        }

        return ans;
    }
}

// Approach 2: Better (Sorting + Binary Search + Per-Query Bitwise Trie)
class MaxXORWithElementBetter {

    static class TrieNode {
        TrieNode[] children = new TrieNode[2];
    }

    private void insert(TrieNode root, int num) {
        TrieNode node = root;
        for (int i = 29; i >= 0; i--) {
            int bit = (num >> i) & 1;
            if (node.children[bit] == null) {
                node.children[bit] = new TrieNode();
            }
            node = node.children[bit];
        }
    }

    private int queryTrie(TrieNode root, int x) {
        TrieNode node = root;
        int maxXor = 0;
        for (int i = 29; i >= 0; i--) {
            int bit = (x >> i) & 1;
            int toggledBit = 1 - bit;
            if (node.children[toggledBit] != null) {
                maxXor |= (1 << i);
                node = node.children[toggledBit];
            } else {
                node = node.children[bit];
            }
        }
        return maxXor;
    }

    private int upperBound(int[] nums, int target) {
        int low = 0, high = nums.length;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] <= target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    public int[] maximizeXor(int[] nums, int[][] queries) {

        int[] sortedNums = nums.clone();
        Arrays.sort(sortedNums);

        int q = queries.length;
        int[] ans = new int[q];

        for (int i = 0; i < q; i++) {
            int x = queries[i][0];
            int m = queries[i][1];

            int limitIdx = upperBound(sortedNums, m);
            if (limitIdx == 0) {
                ans[i] = -1;
                continue;
            }

            TrieNode root = new TrieNode();
            for (int j = 0; j < limitIdx; j++) {
                insert(root, sortedNums[j]);
            }

            ans[i] = queryTrie(root, x);
        }

        return ans;
    }
}

// Approach 3: Optimized (Offline Queries + Sorting + Single Bitwise Trie)
class MaxXORWithElementOptimized {

    static class TrieNode {
        TrieNode[] children = new TrieNode[2];
    }

    private void insert(TrieNode root, int num) {
        TrieNode node = root;
        for (int i = 29; i >= 0; i--) {
            int bit = (num >> i) & 1;
            if (node.children[bit] == null) {
                node.children[bit] = new TrieNode();
            }
            node = node.children[bit];
        }
    }

    private int queryTrie(TrieNode root, int x) {
        TrieNode node = root;
        int maxXor = 0;
        for (int i = 29; i >= 0; i--) {
            int bit = (x >> i) & 1;
            int toggledBit = 1 - bit;
            if (node.children[toggledBit] != null) {
                maxXor |= (1 << i);
                node = node.children[toggledBit];
            } else {
                node = node.children[bit];
            }
        }
        return maxXor;
    }

    public int[] maximizeXor(int[] nums, int[][] queries) {

        int[] sortedNums = nums.clone();
        Arrays.sort(sortedNums);

        int q = queries.length;
        int[][] offlineQueries = new int[q][3];
        for (int i = 0; i < q; i++) {
            offlineQueries[i][0] = queries[i][0]; // xi
            offlineQueries[i][1] = queries[i][1]; // mi
            offlineQueries[i][2] = i;             // original index
        }

        // Sort queries by mi ascending
        Arrays.sort(offlineQueries, (a, b) -> Integer.compare(a[1], b[1]));

        int[] ans = new int[q];
        TrieNode root = new TrieNode();
        int idx = 0;
        int n = sortedNums.length;

        for (int[] query : offlineQueries) {
            int x = query[0];
            int m = query[1];
            int originalIdx = query[2];

            // Insert all elements <= m into the Trie
            while (idx < n && sortedNums[idx] <= m) {
                insert(root, sortedNums[idx]);
                idx++;
            }

            if (idx == 0) {
                ans[originalIdx] = -1;
            } else {
                ans[originalIdx] = queryTrie(root, x);
            }
        }

        return ans;
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        int[] nums = {0, 1, 2, 3, 4};
        int[][] queries = {{3, 1}, {1, 3}, {5, 6}};

        MaxXORWithElementBrute brute = new MaxXORWithElementBrute();
        System.out.println("Brute Force Output: " + Arrays.toString(brute.maximizeXor(nums, queries))); // [3, 3, 7]

        MaxXORWithElementBetter better = new MaxXORWithElementBetter();
        System.out.println("Better Output: " + Arrays.toString(better.maximizeXor(nums, queries))); // [3, 3, 7]

        MaxXORWithElementOptimized optimized = new MaxXORWithElementOptimized();
        System.out.println("Optimized Output: " + Arrays.toString(optimized.maximizeXor(nums, queries))); // [3, 3, 7]
    }
}
