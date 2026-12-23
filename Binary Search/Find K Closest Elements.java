/*
Problem: Find K Closest Elements

Given a sorted integer array arr, two integers k and x,
return the k closest integers to x in the array.
The result should also be sorted in ascending order.

An integer a is closer to x than an integer b if:
- |a - x| < |b - x|, OR
- |a - x| == |b - x| and a < b

Source: LeetCode Problem #658
https://leetcode.com

Approaches:

1. Brute Force (Custom Sorting)
   - Idea:
     - Convert array elements into a list.
     - Sort the list based on absolute distance from x.
     - Take the first k elements and sort them in ascending order.

   - Time Complexity: O(n log n + k log k)
   - Space Complexity: O(n)

2. Better (Two Pointers)
   - Idea:
     - Start with two pointers at both ends (left = 0, right = n - 1).
     - Shrink the window until its size becomes k by removing
       whichever end element is farther from x.

   - Time Complexity: O(n - k)
   - Space Complexity: O(1) (excluding output list)

3. Optimized (Binary Search + Sliding Window)
   - Idea:
     - Binary search for the optimal starting index of the k-length
       window in the range [0, n - k].
     - Compare distance of arr[mid] vs arr[mid + k] from x to decide
       which direction to shift the window.

   - Time Complexity: O(log(n - k) + k)
   - Space Complexity: O(1) (excluding output list)

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force (Custom Sorting)
class FindKClosestBrute {

    public List<Integer> findClosestElements(int[] arr, int k, int x) {

        List<Integer> list = new ArrayList<>();
        for (int num : arr) {
            list.add(num);
        }

        // Sort by distance to x; tie-break by smaller value
        Collections.sort(list, (a, b) -> {
            int diffA = Math.abs(a - x);
            int diffB = Math.abs(b - x);
            return diffA == diffB ? a - b : diffA - diffB;
        });

        // Pick top k closest and sort ascending
        List<Integer> result = list.subList(0, k);
        Collections.sort(result);

        return result;
    }
}

// Approach 2: Better (Two Pointers)
class FindKClosestBetter {

    public List<Integer> findClosestElements(int[] arr, int k, int x) {

        int left = 0;
        int right = arr.length - 1;

        // Shrink window until size is k
        while (right - left >= k) {
            if (Math.abs(arr[left] - x) > Math.abs(arr[right] - x)) {
                left++;
            } else {
                right--;
            }
        }

        List<Integer> result = new ArrayList<>();
        for (int i = left; i <= right; i++) {
            result.add(arr[i]);
        }

        return result;
    }
}

// Approach 3: Optimized (Binary Search + Sliding Window)
class FindKClosestOptimized {

    public List<Integer> findClosestElements(int[] arr, int k, int x) {

        int left = 0;
        int right = arr.length - k;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (x - arr[mid] > arr[mid + k] - x) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        List<Integer> result = new ArrayList<>();
        for (int i = left; i < left + k; i++) {
            result.add(arr[i]);
        }

        return result;
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        int k = 4;
        int x = 3;

        FindKClosestBrute brute = new FindKClosestBrute();
        System.out.println("Brute Force Output: " + brute.findClosestElements(arr, k, x)); // [1, 2, 3, 4]

        FindKClosestBetter better = new FindKClosestBetter();
        System.out.println("Better Output: " + better.findClosestElements(arr, k, x)); // [1, 2, 3, 4]

        FindKClosestOptimized optimized = new FindKClosestOptimized();
        System.out.println("Optimized Output: " + optimized.findClosestElements(arr, k, x)); // [1, 2, 3, 4]
    }
}
