/*
Problem: Find First and Last Position of Element in Sorted Array

Given an array of integers nums sorted in non-decreasing order, find the starting and ending position of a given target value.

If target is not found in the array, return [-1, -1].

You must write an algorithm with O(log n) runtime complexity.

Source: LeetCode Problem #34
https://leetcode.com

Approaches:

1. Brute Force
   - Idea:
     - Traverse the array linearly from left to right.
     - Set `first` on the first occurrence of `target` and update `last` on every occurrence.

   - Time Complexity: O(n)
   - Space Complexity: O(1)

2. Better
   - Idea:
     - Use standard Binary Search to find any index where `nums[mid] == target`.
     - Expand outward with two pointers (`left` and `right`) while adjacent elements equal `target`.
     - Degrades to O(n) in the worst case when all elements in the array equal `target`.

   - Time Complexity: O(log n) average, O(n) worst case
   - Space Complexity: O(1)

3. Optimized
   - Idea:
     - Run two separate Binary Searches:
       1. Find the **first** (leftmost) occurrence: when `nums[mid] == target`, record `mid` and continue searching left (`high = mid - 1`).
       2. Find the **last** (rightmost) occurrence: when `nums[mid] == target`, record `mid` and continue searching right (`low = mid + 1`).

   - Time Complexity: O(log n)
   - Space Complexity: O(1)

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force
class SearchRangeBrute {

    public int[] searchRange(int[] nums, int target) {

        int first = -1;
        int last = -1;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) {
                if (first == -1) {
                    first = i;
                }
                last = i;
            }
        }

        return new int[]{first, last};
    }
}

// Approach 2: Better
class SearchRangeBetter {

    public int[] searchRange(int[] nums, int target) {

        int low = 0;
        int high = nums.length - 1;
        int foundIndex = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] == target) {
                foundIndex = mid;
                break;
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        if (foundIndex == -1) {
            return new int[]{-1, -1};
        }

        int first = foundIndex;
        int last = foundIndex;

        while (first > 0 && nums[first - 1] == target) {
            first--;
        }
        while (last < nums.length - 1 && nums[last + 1] == target) {
            last++;
        }

        return new int[]{first, last};
    }
}

// Approach 3: Optimized
class SearchRangeOptimized {

    public int[] searchRange(int[] nums, int target) {

        int first = findFirst(nums, target);
        if (first == -1) {
            return new int[]{-1, -1};
        }

        int last = findLast(nums, target);
        return new int[]{first, last};
    }

    private int findFirst(int[] nums, int target) {

        int low = 0;
        int high = nums.length - 1;
        int first = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] == target) {
                first = mid;
                high = mid - 1; // Keep searching left for an earlier occurrence
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return first;
    }

    private int findLast(int[] nums, int target) {

        int low = 0;
        int high = nums.length - 1;
        int last = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] == target) {
                last = mid;
                low = mid + 1; // Keep searching right for a later occurrence
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return last;
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        int[] nums = {5, 7, 7, 8, 8, 10};
        int target = 8;

        SearchRangeBrute brute = new SearchRangeBrute();
        System.out.println("Brute Force Output: " + Arrays.toString(brute.searchRange(nums, target))); // [3, 4]

        SearchRangeBetter better = new SearchRangeBetter();
        System.out.println("Better Output: " + Arrays.toString(better.searchRange(nums, target))); // [3, 4]

        SearchRangeOptimized optimized = new SearchRangeOptimized();
        System.out.println("Optimized Output: " + Arrays.toString(optimized.searchRange(nums, target))); // [3, 4]
    }
}
