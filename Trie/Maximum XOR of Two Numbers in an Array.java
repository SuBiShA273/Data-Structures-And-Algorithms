/*
Problem: Maximum XOR of Two Numbers in an Array

You are given an integer array nums.

Return the maximum result of nums[i] XOR nums[j], where 0 <= i <= j < n.

Source: LeetCode Problem #421
https://leetcode.com

Approaches:

1. Brute Force
   - Idea:
     - Use two nested loops to compute the XOR of every possible pair (i, j).
     - Track and return the maximum XOR value encountered.

   - Time Complexity: O(n²)
   - Space Complexity: O(1)

2. Better (Bitmask + HashSet)
   - Idea:
     - Build the maximum XOR answer bit by bit from the most significant bit (30) down to 0.
     - Use a bitmask to extract the top prefixes of all numbers and store them in a HashSet.
     - Assume the current bit of the answer can be set to 1 (candidate = maxXor | (1 << i)).
     - Check if two prefixes exist such that p1 ^ p2 == candidate (equivalent to p1 ^ candidate == p2).

   - Time Complexity: O(n * 31) -> O(n)
   - Space Complexity: O(n)

3. Optimized (Bitwise Trie)
   - Idea:
     - Insert the binary representation of each number into a 2-child Trie (0 and 1) from MSB to LSB.
     - Simultaneously query the Trie for each number by greedily choosing the opposite bit (1 - bit) whenever available.
     - Differing bits yield 1 in XOR, guaranteeing the maximum possible XOR for each element.

   - Time Complexity: O(n * L) -> O(n), where L is the bit length of max(nums) (at most 31)
   - Space Complexity: O(n * L) -> O(n) for Trie nodes

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force
class MaxXORBrute {

    public int findMaximumXOR(int[] nums) {

        int n = nums.length;
        int maxXor = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                maxXor = Math.max(maxXor, nums[i] ^ nums[j]);
            }
        }

        return maxXor;
    }
}

// Approach 2: Better (Bitmask + HashSet)
class MaxXORBetter {

    public int findMaximumXOR(int[] nums) {

        int maxXor = 0;
        int mask = 0;

        for (int i = 30; i >= 0; i--) {

            mask |= (1 << i);
            Set<Integer> prefixes = new HashSet<>();

            for (int num : nums) {
                prefixes.add(num & mask);
            }

            int candidate = maxXor | (1 << i);

            for (int prefix : prefixes) {
                if (prefixes.contains(prefix ^ candidate)) {
                    maxXor = candidate;
                    break;
                }
            }
        }

        return maxXor;
    }
}

// Approach 3: Optimized (Bitwise Trie)
class MaxXOROptimized {

    static class TrieNode {
        TrieNode[] children = new TrieNode[2];
    }

    public int findMaximumXOR(int[] nums) {

        TrieNode root = new TrieNode();
        int maxXor = 0;

        int maxNum = 0;
        for (int num : nums) {
            maxNum = Math.max(maxNum, num);
        }
        int maxBit = maxNum == 0 ? 0 : 31 - Integer.numberOfLeadingZeros(maxNum);

        for (int num : nums) {

            TrieNode node = root;
            TrieNode xorNode = root;
            int currXor = 0;

            for (int i = maxBit; i >= 0; i--) {

                int bit = (num >> i) & 1;

                if (node.children[bit] == null) {
                    node.children[bit] = new TrieNode();
                }
                node = node.children[bit];

                int toggledBit = 1 - bit;
                if (xorNode.children[toggledBit] != null) {
                    currXor |= (1 << i);
                    xorNode = xorNode.children[toggledBit];
                } else {
                    xorNode = xorNode.children[bit];
                }
            }

            maxXor = Math.max(maxXor, currXor);
        }

        return maxXor;
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        int[] nums = {3, 10, 5, 25, 2, 8};

        MaxXORBrute brute = new MaxXORBrute();
        System.out.println("Brute Force Output: " + brute.findMaximumXOR(nums)); // 28

        MaxXORBetter better = new MaxXORBetter();
        System.out.println("Better Output: " + better.findMaximumXOR(nums)); // 28

        MaxXOROptimized optimized = new MaxXOROptimized();
        System.out.println("Optimized Output: " + optimized.findMaximumXOR(nums)); // 28
    }
}
