/*
Problem: Maximum Sum Circular Subarray

Given a circular integer array nums of length n,
return the maximum possible sum of a non-empty subarray of nums.

A circular array means the end of the array connects
to the beginning of the array.

A subarray may only include each element of the
fixed buffer nums at most once.

Source: LeetCode Problem #918
https://leetcode.com

Approaches:

1. Brute Force
   - Idea:
     - Treat every index i as a starting point.
     - Traverse up to n elements circularly using modulo (% n).
     - Calculate running sum and update maximum sum.

   - Time Complexity: O(n²)
   - Space Complexity: O(1)

2. Better (Prefix + Suffix Max)
   - Idea:
     - Case 1: Standard non-wrapping max subarray via Kadane's.
     - Case 2: Wrapping subarray = prefix sum [0..i] + max suffix sum [i+1..n-1].
     - Precompute max suffix sums from right to left.

   - Time Complexity: O(n)
   - Space Complexity: O(n)

3. Optimized (Kadane's Max & Min)
   - Idea:
     - Find total sum, standard max subarray sum, and min subarray sum.
     - Wrapping max sum = Total Sum - Minimum Subarray Sum.
     - Edge Case: If all elements are negative (maxSum < 0), return maxSum.

   - Time Complexity: O(n)
   - Space Complexity: O(1)

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force
class MaxCircularSubarrayBrute {

    public int maxSubarraySumCircular(int[] nums) {

        int n = nums.length;
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {

            int currSum = 0;

            for (int len = 0; len < n; len++) {
                int idx = (i + len) % n;
                currSum += nums[idx];
                maxSum = Math.max(maxSum, currSum);
            }
        }

        return maxSum;
    }
}

// Approach 2: Better (Prefix + Suffix Max)
class MaxCircularSubarrayBetter {

    public int maxSubarraySumCircular(int[] nums) {

        int n = nums.length;

        // Precompute maximum suffix sums
        int[] rightMax = new int[n];
        rightMax[n - 1] = nums[n - 1];
        int suffixSum = nums[n - 1];

        for (int i = n - 2; i >= 0; i--) {
            suffixSum += nums[i];
            rightMax[i] = Math.max(rightMax[i + 1], suffixSum);
        }

        int maxSum = nums[0];
        int currMax = 0;
        int prefixSum = 0;

        for (int i = 0; i < n; i++) {

            // Normal Kadane's for non-wrapping case
            currMax = Math.max(nums[i], currMax + nums[i]);
            maxSum = Math.max(maxSum, currMax);

            // Wrapping case: prefix [0..i] + max suffix [i+1..n-1]
            prefixSum += nums[i];
            if (i + 1 < n) {
                maxSum = Math.max(maxSum, prefixSum + rightMax[i + 1]);
            }
        }

        return maxSum;
    }
}

// Approach 3: Optimized (Kadane's Max & Min)
class MaxCircularSubarrayOptimized {

    public int maxSubarraySumCircular(int[] nums) {

        int totalSum = 0;
        int currMax = 0, maxSum = nums[0];
        int currMin = 0, minSum = nums[0];

        for (int num : nums) {

            totalSum += num;

            // Standard Kadane's for maximum subarray
            currMax = Math.max(num, currMax + num);
            maxSum = Math.max(maxSum, currMax);

            // Inverted Kadane's for minimum subarray
            currMin = Math.min(num, currMin + num);
            minSum = Math.min(minSum, currMin);
        }

        // Edge case: all numbers are negative
        if (maxSum < 0) {
            return maxSum;
        }

        return Math.max(maxSum, totalSum - minSum);
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        int[] nums = {5, -3, 5};

        MaxCircularSubarrayBrute brute = new MaxCircularSubarrayBrute();
        System.out.println("Brute Force Output: " + brute.maxSubarraySumCircular(nums)); // 10

        MaxCircularSubarrayBetter better = new MaxCircularSubarrayBetter();
        System.out.println("Better Output: " + better.maxSubarraySumCircular(nums)); // 10

        MaxCircularSubarrayOptimized optimized = new MaxCircularSubarrayOptimized();
        System.out.println("Optimized Output: " + optimized.maxSubarraySumCircular(nums)); // 10
    }
}
