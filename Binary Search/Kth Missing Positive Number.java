/*
Problem: Kth Missing Positive Number

Given an array arr of positive integers sorted in a strictly increasing order,
and an integer k.

Return the kth positive integer that is missing from this array.

Source: LeetCode Problem #1539
https://leetcode.com

Approaches:

1. Brute Force (HashSet / Boolean Lookup)
   - Idea:
     - Store all elements of arr in a HashSet for O(1) lookup.
     - Iterate through positive integers starting from 1 upwards.
     - Increment a missing counter whenever the current integer is not in the set,
       and return it once the count reaches k.

   - Time Complexity: O(n + k)
   - Space Complexity: O(n)

2. Better (Linear Scan with Target Shifting)
   - Idea:
     - Start with the assumption that the kth missing number is k (if all elements
       in arr were greater than k).
     - Iterate through arr from left to right. Every element <= k pushes the
       kth missing number up by 1, so increment k.
     - Once an element > k is encountered, break early since no remaining elements
       can affect the count.

   - Time Complexity: O(n)
   - Space Complexity: O(1)

3. Optimized (Binary Search on Missing Count)
   - Idea:
     - Since arr is strictly increasing, the number of missing positive integers
       before index m is given by: missing = arr[m] - m - 1.
     - This missing count is monotonically non-decreasing, allowing Binary Search
       to find the last index r where missing < k.
     - Once l and r cross (l = r + 1), the kth missing number is r + k + 1 (or l + k).

   - Time Complexity: O(log n)
   - Space Complexity: O(1)

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force (HashSet Lookup)
class KthMissingBrute {

    public int findKthPositive(int[] arr, int k) {
        Set<Integer> present = new HashSet<>();
        for (int num : arr) {
            present.add(num);
        }

        int current = 1;
        int missingCount = 0;

        while (true) {
            if (!present.contains(current)) {
                missingCount++;
                if (missingCount == k) {
                    return current;
                }
            }
            current++;
        }
    }
}

// Approach 2: Better (Linear Scan with Target Shifting)
class KthMissingBetter {

    public int findKthPositive(int[] arr, int k) {
        for (int num : arr) {
            if (num <= k) {
                k++; // Each existing number <= k shifts the kth missing number right by 1
            } else {
                break;
            }
        }
        return k;
    }
}

// Approach 3: Optimized (Binary Search on Missing Count)
class KthMissingOptimized {

    public int findKthPositive(int[] arr, int k) {
        int l = 0;
        int r = arr.length - 1;

        while (l <= r) {
            int m = l + (r - l) / 2;
            int miss = arr[m] - m - 1;

            if (miss < k) {
                l = m + 1;
            } else {
                r = m - 1;
            }
        }

        return r + k + 1; // Equivalent to l + k
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        int[] arr = {2, 3, 4, 7, 11};
        int k = 5;

        KthMissingBrute brute = new KthMissingBrute();
        System.out.println("Brute Force Output: " + brute.findKthPositive(arr, k)); // 9

        KthMissingBetter better = new KthMissingBetter();
        System.out.println("Better Output: " + better.findKthPositive(arr, k)); // 9

        KthMissingOptimized optimized = new KthMissingOptimized();
        System.out.println("Optimized Output: " + optimized.findKthPositive(arr, k)); // 9
    }
}
