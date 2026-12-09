/*
Problem: Contains Duplicate II

Given an integer array nums and an integer k, return true if there are two distinct 
indices i and j in the array such that:
- nums[i] == nums[j]
- abs(i - j) <= k

Source: LeetCode Problem #219
https://leetcode.com

Approaches:

1. Brute Force (Nested Loops)
   - Idea:
     - Check every pair of indices (i, j) where i < j and j - i <= k.
     - If nums[i] == nums[j], return true immediately.
     - If no such pair is found after checking all valid windows, return false.

   - Time Complexity: O(n * min(n, k)) -> O(n * k)
   - Space Complexity: O(1)

2. Better (HashMap Tracking Last Seen Index)
   - Idea:
     - Use a HashMap to store each element as the key and its most recent index as the value.
     - Iterate through the array: if `nums[i]` already exists in the map, check if `i - map.get(nums[i]) <= k`.
     - If true, return true; otherwise, update `map.put(nums[i], i)` with the latest index.

   - Time Complexity: O(n)
   - Space Complexity: O(n) in the worst case when all elements are distinct

3. Optimized (Sliding Window + HashSet)
   - Idea:
     - Maintain a HashSet that acts as a sliding window of at most `k` elements behind the current index `i`.
     - Before adding `nums[i]`, check if it already exists in the window; if so, return true.
     - Add `nums[i]` to the set, and if the window size exceeds `k` (`i >= k`), remove `nums[i - k]`.

   - Time Complexity: O(n)
   - Space Complexity: O(min(n, k)) auxiliary space

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force
class ContainsDuplicateIIBrute {

    public boolean containsNearbyDuplicate(int[] nums, int k) {

        int n = nums.length;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n && j <= i + k; j++) {
                if (nums[i] == nums[j]) {
                    return true;
                }
            }
        }

        return false;
    }
}

// Approach 2: Better (HashMap)
class ContainsDuplicateIIBetter {

    public boolean containsNearbyDuplicate(int[] nums, int k) {

        Map<Integer, Integer> lastSeen = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            if (lastSeen.containsKey(nums[i])) {
                if (i - lastSeen.get(nums[i]) <= k) {
                    return true;
                }
            }
            lastSeen.put(nums[i], i);
        }

        return false;
    }
}

// Approach 3: Optimized (Sliding Window + HashSet)
class ContainsDuplicateIIOptimized {

    public boolean containsNearbyDuplicate(int[] nums, int k) {

        Set<Integer> window = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
            if (window.contains(nums[i])) {
                return true;
            }

            window.add(nums[i]);

            if (window.size() > k) {
                window.remove(nums[i - k]);
            }
        }

        return false;
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        int[] nums = {1, 2, 3, 1};
        int k = 3;

        ContainsDuplicateIIBrute brute = new ContainsDuplicateIIBrute();
        System.out.println("Brute Force Output: " + brute.containsNearbyDuplicate(nums, k)); // true

        ContainsDuplicateIIBetter better = new ContainsDuplicateIIBetter();
        System.out.println("Better Output: " + better.containsNearbyDuplicate(nums, k)); // true

        ContainsDuplicateIIOptimized optimized = new ContainsDuplicateIIOptimized();
        System.out.println("Optimized Output: " + optimized.containsNearbyDuplicate(nums, k)); // true
    }
}
