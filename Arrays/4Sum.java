/*
Problem: 4Sum

Given an array nums of n integers, return an array of all the unique quadruplets [nums[a], nums[b], nums[c], nums[d]] such that:
- 0 <= a, b, c, d < n
- a, b, c, and d are distinct.
- nums[a] + nums[b] + nums[c] + nums[d] == target

You may return the answer in any order.

Source: LeetCode Problem #18
https://leetcode.com

Approaches:

1. Brute Force
   - Idea:
     - Use four nested loops to check every possible quadruplet (i, j, k, l).
     - Use `long` for the sum to prevent integer overflow.
     - Sort each valid quadruplet and store it in a Set to avoid duplicates.

   - Time Complexity: O(n⁴ * log(unique quadruplets))
   - Space Complexity: O(unique quadruplets)

2. Better
   - Idea:
     - Fix the first two elements `nums[i]` and `nums[j]`, reducing the problem to 2Sum.
     - Use a HashSet to track elements seen between `j + 1` and `k - 1`.
     - Check if `fourth = target - (nums[i] + nums[j] + nums[k])` exists in the HashSet.
     - Sort each valid quadruplet and add it to a Set to eliminate duplicates.

   - Time Complexity: O(n³ * log(unique quadruplets))
   - Space Complexity: O(n) + O(unique quadruplets)

3. Optimized
   - Idea:
     - Sort the array first.
     - Fix two elements `nums[i]` and `nums[j]` using two outer loops, skipping duplicates at each level.
     - Use two pointers (`k = j + 1`, `l = n - 1`) to find pairs summing to `target - (nums[i] + nums[j])`.
     - Skip duplicate elements at `k` and `l` after finding a valid quadruplet.

   - Time Complexity: O(n³)
   - Space Complexity: O(1) auxiliary space (excluding output list)

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force
class FourSumBrute {

    public List<List<Integer>> fourSum(int[] nums, int target) {

        int n = nums.length;
        Set<List<Integer>> set = new HashSet<>();

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                for (int k = j + 1; k < n; k++) {
                    for (int l = k + 1; l < n; l++) {

                        long sum = (long) nums[i] + nums[j] + nums[k] + nums[l];

                        if (sum == target) {
                            List<Integer> quad = Arrays.asList(nums[i], nums[j], nums[k], nums[l]);
                            Collections.sort(quad);
                            set.add(quad);
                        }
                    }
                }
            }
        }

        return new ArrayList<>(set);
    }
}

// Approach 2: Better
class FourSumBetter {

    public List<List<Integer>> fourSum(int[] nums, int target) {

        int n = nums.length;
        Set<List<Integer>> resultSet = new HashSet<>();

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {

                Set<Long> seen = new HashSet<>();

                for (int k = j + 1; k < n; k++) {

                    long sumOfThree = (long) nums[i] + nums[j] + nums[k];
                    long fourth = (long) target - sumOfThree;

                    if (seen.contains(fourth)) {
                        List<Integer> quad = Arrays.asList(nums[i], nums[j], nums[k], (int) fourth);
                        Collections.sort(quad);
                        resultSet.add(quad);
                    }

                    seen.add((long) nums[k]);
                }
            }
        }

        return new ArrayList<>(resultSet);
    }
}

// Approach 3: Optimized
class FourSumOptimized {

    public List<List<Integer>> fourSum(int[] nums, int target) {

        Arrays.sort(nums);
        int n = nums.length;
        List<List<Integer>> res = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            for (int j = i + 1; j < n; j++) {

                if (j > i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }

                int k = j + 1;
                int l = n - 1;

                while (k < l) {

                    long sum = (long) nums[i] + nums[j] + nums[k] + nums[l];

                    if (sum < target) {
                        k++;
                    } else if (sum > target) {
                        l--;
                    } else {
                        res.add(Arrays.asList(nums[i], nums[j], nums[k], nums[l]));
                        k++;
                        l--;

                        while (k < l && nums[k] == nums[k - 1]) {
                            k++;
                        }
                        while (k < l && nums[l] == nums[l + 1]) {
                            l--;
                        }
                    }
                }
            }
        }

        return res;
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        int[] nums = {1, 0, -1, 0, -2, 2};
        int target = 0;

        FourSumBrute brute = new FourSumBrute();
        System.out.println("Brute Force Output: " + brute.fourSum(nums, target)); // [[-2, -1, 1, 2], [-2, 0, 0, 2], [-1, 0, 0, 1]]

        FourSumBetter better = new FourSumBetter();
        System.out.println("Better Output: " + better.fourSum(nums, target)); // [[-2, -1, 1, 2], [-2, 0, 0, 2], [-1, 0, 0, 1]]

        FourSumOptimized optimized = new FourSumOptimized();
        System.out.println("Optimized Output: " + optimized.fourSum(nums, target)); // [[-2, -1, 1, 2], [-2, 0, 0, 2], [-1, 0, 0, 1]]
    }
}
