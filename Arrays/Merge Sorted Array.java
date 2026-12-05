/*
Problem: Merge Sorted Array

You are given two integer arrays nums1 and nums2, sorted in non-decreasing order, and two integers m and n, representing the number of elements in nums1 and nums2 respectively.

Merge nums1 and nums2 into a single array sorted in non-decreasing order.
The final sorted array should not be returned by the function, but instead be stored inside the array nums1. To accommodate this, nums1 has a length of m + n, where the first m elements denote the elements that should be merged, and the last n elements are set to 0 and should be ignored. nums2 has a length of n.

Source: LeetCode Problem #88
https://leetcode.com

Approaches:

1. Brute Force
   - Idea:
     - Copy all `n` elements from `nums2` into the empty trailing slots of `nums1` (starting at index `m`).
     - Sort the entire `nums1` array using `Arrays.sort()`.

   - Time Complexity: O((m + n) * log(m + n))
   - Space Complexity: O(1) auxiliary space (or O(log(m + n)) depending on the sorting algorithm's recursion stack)

2. Better
   - Idea:
     - Create a temporary array `temp` of size `m + n`.
     - Use two pointers (`i = 0`, `j = 0`) to compare elements from the start of `nums1` and `nums2` and place the smaller one into `temp`.
     - Copy any remaining elements from `nums1` or `nums2` into `temp`.
     - Copy all elements from `temp` back into `nums1`.

   - Time Complexity: O(m + n)
   - Space Complexity: O(m + n)

3. Optimized
   - Idea:
     - Fill `nums1` from back to front so existing elements in `nums1` are never overwritten.
     - Use three pointers: `i = m - 1` (end of valid `nums1`), `j = n - 1` (end of `nums2`), and `ind = m + n - 1` (end of `nums1`).
     - Compare `nums1[i]` and `nums2[j]`, placing the larger value at `nums1[ind]` and moving pointers backward.
     - Copy any remaining elements from `nums2` into the front of `nums1` (`while (j >= 0)`).

   - Time Complexity: O(m + n)
   - Space Complexity: O(1)

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force
class MergeSortedArrayBrute {

    public void merge(int[] nums1, int m, int[] nums2, int n) {

        for (int j = 0; j < n; j++) {
            nums1[m + j] = nums2[j];
        }

        Arrays.sort(nums1);
    }
}

// Approach 2: Better
class MergeSortedArrayBetter {

    public void merge(int[] nums1, int m, int[] nums2, int n) {

        int[] temp = new int[m + n];
        int i = 0, j = 0, k = 0;

        while (i < m && j < n) {
            if (nums1[i] <= nums2[j]) {
                temp[k++] = nums1[i++];
            } else {
                temp[k++] = nums2[j++];
            }
        }

        while (i < m) {
            temp[k++] = nums1[i++];
        }

        while (j < n) {
            temp[k++] = nums2[j++];
        }

        for (int idx = 0; idx < m + n; idx++) {
            nums1[idx] = temp[idx];
        }
    }
}

// Approach 3: Optimized
class MergeSortedArrayOptimized {

    public void merge(int[] nums1, int m, int[] nums2, int n) {

        int i = m - 1;
        int j = n - 1;
        int ind = m + n - 1;

        while (i >= 0 && j >= 0) {
            if (nums1[i] > nums2[j]) {
                nums1[ind--] = nums1[i--];
            } else {
                nums1[ind--] = nums2[j--];
            }
        }

        while (j >= 0) {
            nums1[ind--] = nums2[j--];
        }
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        int[] nums2 = {2, 5, 6};
        int m = 3, n = 3;

        int[] nums1Brute = {1, 2, 3, 0, 0, 0};
        MergeSortedArrayBrute brute = new MergeSortedArrayBrute();
        brute.merge(nums1Brute, m, nums2, n);
        System.out.println("Brute Force Output: " + Arrays.toString(nums1Brute)); // [1, 2, 2, 3, 5, 6]

        int[] nums1Better = {1, 2, 3, 0, 0, 0};
        MergeSortedArrayBetter better = new MergeSortedArrayBetter();
        better.merge(nums1Better, m, nums2, n);
        System.out.println("Better Output: " + Arrays.toString(nums1Better)); // [1, 2, 2, 3, 5, 6]

        int[] nums1Optimized = {1, 2, 3, 0, 0, 0};
        MergeSortedArrayOptimized optimized = new MergeSortedArrayOptimized();
        optimized.merge(nums1Optimized, m, nums2, n);
        System.out.println("Optimized Output: " + Arrays.toString(nums1Optimized)); // [1, 2, 2, 3, 5, 6]
    }
}
