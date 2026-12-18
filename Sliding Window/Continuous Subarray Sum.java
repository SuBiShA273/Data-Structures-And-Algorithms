/*
Problem: Continuous Subarray Sum

Given an integer array nums and an integer k, return true if nums has a good
subarray or false otherwise.

A good subarray is a subarray where:
- Its length is at least two, and
- The sum of the elements of the subarray is a multiple of k.

Note:
- A subarray is a contiguous part of the array.
- An integer x is a multiple of k if there exists an integer n such that x = n * k.
  0 is always a multiple of k.

Source: LeetCode Problem #523
https://leetcode.com

Approaches:

1. Brute Force
   - Idea:
     - Generate all possible subarrays starting at index i and ending at index j (j >= i + 1).
     - Calculate the sum for each subarray by iterating from i to j.
     - Check if sum % k == 0.

   - Time Complexity: O(n³)
   - Space Complexity: O(1)

2. Better (Running Sum / Prefix Sum)
   - Idea:
     - Fix the starting index i and maintain a running sum as j moves forward.
     - Whenever j - i + 1 >= 2 (i.e., j >= i + 1), check if runningSum % k == 0.
     - Eliminates the innermost loop needed to recompute subarray sums.

   - Time Complexity: O(n²)
   - Space Complexity: O(1)

3. Optimized (Prefix Sum + HashMap Remainder)
   - Idea:
     - If two prefix sums have the same remainder when divided by k,
       the subarray between them has a sum divisible by k.
     - Store (prefixSum % k) -> earliest index seen in a HashMap.
     - Initialize map with (0, -1) to handle valid subarrays starting at index 0.
     - If the same remainder is seen again and (currentIndex - storedIndex >= 2),
       return true.

   - Time Complexity: O(n)
   - Space Complexity: O(min(n, k))

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force
class ContinuousSubarraySumBrute {

    public boolean checkSubarraySum(int[] nums, int k) {

        int n = nums.length;

        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n; j++) {

                int sum = 0;

                for (int idx = i; idx <= j; idx++) {
                    sum += nums[idx];
                }

                if (sum % k == 0) {
                    return true;
                }
            }
        }

        return false;
    }
}

// Approach 2: Better
class ContinuousSubarraySumBetter {

    public boolean checkSubarraySum(int[] nums, int k) {

        int n = nums.length;

        for (int i = 0; i < n; i++) {

            int sum = nums[i];

            for (int j = i + 1; j < n; j++) {

                sum += nums[j];

                if (sum % k == 0) {
                    return true;
                }
            }
        }

        return false;
    }
}

// Approach 3: Optimized
class ContinuousSubarraySumOptimized {

    public boolean checkSubarraySum(int[] nums, int k) {

        Map<Integer, Integer> remainderMap = new HashMap<>();
        remainderMap.put(0, -1);

        int prefixSum = 0;

        for (int i = 0; i < nums.length; i++) {

            prefixSum += nums[i];
            int rem = prefixSum % k;

            if (remainderMap.containsKey(rem)) {

                if (i - remainderMap.get(rem) >= 2) {
                    return true;
                }
            } else {
                remainderMap.put(rem, i);
            }
        }

        return false;
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        int[] nums = {23, 2, 4, 6, 7};
        int k = 6;

        ContinuousSubarraySumBrute brute = new ContinuousSubarraySumBrute();
        System.out.println("Brute Force Output: " + brute.checkSubarraySum(nums, k)); // true

        ContinuousSubarraySumBetter better = new ContinuousSubarraySumBetter();
        System.out.println("Better Output: " + better.checkSubarraySum(nums, k)); // true

        ContinuousSubarraySumOptimized optimized = new ContinuousSubarraySumOptimized();
        System.out.println("Optimized Output: " + optimized.checkSubarraySum(nums, k)); // true
    }
}
