/*
Problem: Reverse Pairs

Given an integer array nums, return the number of reverse pairs in the array.

A reverse pair is a pair (i, j) where:
- 0 <= i < j < nums.length and
- nums[i] > 2 * nums[j]

Source: LeetCode Problem #493
https://leetcode.com

Approaches:

1. Brute Force (Nested Loops)
   - Idea:
     - Check every possible pair (i, j) where i < j.
     - Cast to long when evaluating nums[i] > 2L * nums[j] to prevent
       32-bit integer overflow.

   - Time Complexity: O(n^2)
   - Space Complexity: O(1)

2. Better (Coordinate Compression + Fenwick Tree / BIT)
   - Idea:
     - Collect all nums[i] and 2L * nums[i] values, sort them, and map each
       unique value to a 1-based rank (coordinate compression).
     - Traverse the array from left to right: query how many previously
       inserted elements are strictly greater than 2L * nums[j], then
       insert nums[j] into the Binary Indexed Tree.

   - Time Complexity: O(n log n)
   - Space Complexity: O(n)

3. Optimized (Modified Merge Sort)
   - Idea:
     - Recursively split the array into two halves and count reverse pairs
       within each half.
     - Before merging the two sorted halves, use two pointers to count
       cross-half pairs satisfying nums[i] > 2L * nums[j] in linear time.
     - Merge the two sorted halves to maintain sorted order for parent calls.

   - Time Complexity: O(n log n)
   - Space Complexity: O(n)

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force (Nested Loops)
class ReversePairsBrute {

    public int reversePairs(int[] nums) {
        int count = 0;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if ((long) nums[i] > 2L * nums[j]) {
                    count++;
                }
            }
        }

        return count;
    }
}

// Approach 2: Better (Coordinate Compression + Fenwick Tree / BIT)
class ReversePairsBetter {

    public int reversePairs(int[] nums) {
        // Collect all values and their doubles for coordinate compression
        TreeSet<Long> set = new TreeSet<>();
        for (int num : nums) {
            set.add((long) num);
            set.add(2L * num);
        }

        // Map each unique value to a 1-based rank
        Map<Long, Integer> ranks = new HashMap<>();
        int rank = 1;
        for (long val : set) {
            ranks.put(val, rank++);
        }

        int[] bit = new int[ranks.size() + 1];
        int count = 0;

        for (int j = 0; j < nums.length; j++) {
            int doubleRank = ranks.get(2L * nums[j]);
            // Elements seen so far (j) minus elements <= 2 * nums[j]
            count += j - query(bit, doubleRank);

            int currentRank = ranks.get((long) nums[j]);
            update(bit, currentRank, 1);
        }

        return count;
    }

    private void update(int[] bit, int index, int delta) {
        while (index < bit.length) {
            bit[index] += delta;
            index += index & -index;
        }
    }

    private int query(int[] bit, int index) {
        int sum = 0;
        while (index > 0) {
            sum += bit[index];
            index -= index & -index;
        }
        return sum;
    }
}

// Approach 3: Optimized (Modified Merge Sort)
class ReversePairsOptimized {

    public int reversePairs(int[] nums) {
        if (nums == null || nums.length < 2) {
            return 0;
        }
        return mergeSort(nums, 0, nums.length - 1);
    }

    private int mergeSort(int[] nums, int left, int right) {
        if (left >= right) {
            return 0;
        }

        int mid = left + (right - left) / 2;
        int count = 0;

        count += mergeSort(nums, left, mid);
        count += mergeSort(nums, mid + 1, right);
        count += countPairs(nums, left, mid, right);

        merge(nums, left, mid, right);
        return count;
    }

    private int countPairs(int[] nums, int left, int mid, int right) {
        int count = 0;
        int j = mid + 1;

        for (int i = left; i <= mid; i++) {
            while (j <= right && (long) nums[i] > 2L * nums[j]) {
                j++;
            }
            count += (j - (mid + 1));
        }

        return count;
    }

    private void merge(int[] nums, int left, int mid, int right) {
        int[] temp = new int[right - left + 1];
        int i = left;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= right) {
            if (nums[i] <= nums[j]) {
                temp[k++] = nums[i++];
            } else {
                temp[k++] = nums[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = nums[i++];
        }

        while (j <= right) {
            temp[k++] = nums[j++];
        }

        System.arraycopy(temp, 0, nums, left, temp.length);
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        int[] nums = {2, 4, 3, 5, 1};

        ReversePairsBrute brute = new ReversePairsBrute();
        System.out.println("Brute Force Output: " + brute.reversePairs(nums.clone())); // 3

        ReversePairsBetter better = new ReversePairsBetter();
        System.out.println("Better Output: " + better.reversePairs(nums.clone())); // 3

        ReversePairsOptimized optimized = new ReversePairsOptimized();
        System.out.println("Optimized Output: " + optimized.reversePairs(nums.clone())); // 3
    }
}
