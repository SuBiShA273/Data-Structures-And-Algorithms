/*
Problem: Given an integer array nums sorted in ascending order (with distinct values),
the array is possibly rotated at an unknown pivot index k.
Given a target integer, return the index of target if it is in nums, or -1 if not.
Must run in O(log n) time.

Source: LeetCode Problem #33 → https://leetcode.com

Approaches:
1. Brute Force (Linear Scan)
   - Idea: Iterate through every element in nums and compare with target.
   - Return the index on a match, or -1 if not found.
   - Time Complexity: O(n).
   - Space Complexity: O(1).

2. Optimized (Modified Binary Search)
   - Idea: At any mid index, at least one half (left or right) is strictly sorted.
   - Check which half is sorted, see if target lies inside its bounds, and discard the other half.
   - Time Complexity: O(log n).
   - Space Complexity: O(1).
*/

import java.util.*;

// Approach 1: Brute Force (Linear Scan)
class SearchRotatedBrute {
    public int search(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) {
                return i;
            }
        }
        return -1;
    }
}

// Approach 2: Optimized (Modified Binary Search)
class SearchRotatedOptimized {
    public int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            }

            // Left half is sorted
            if (nums[left] <= nums[mid]) {
                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                // Right half is sorted
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return -1;
    }
}

// Driver class
public class Main {
    public static void main(String[] args) {
        int[] nums1 = {4, 5, 6, 7, 0, 1, 2};
        int target1 = 0;
        int target2 = 3;

        // Test Brute Force
        SearchRotatedBrute brute = new SearchRotatedBrute();
        System.out.println("Brute Force Result (target 0): " + brute.search(nums1, target1)); // 4
        System.out.println("Brute Force Result (target 3): " + brute.search(nums1, target2)); // -1

        // Test Optimized
        SearchRotatedOptimized optimized = new SearchRotatedOptimized();
        System.out.println("Optimized Result (target 0): " + optimized.search(nums1, target1)); // 4
        System.out.println("Optimized Result (target 3): " + optimized.search(nums1, target2)); // -1
    }
}
