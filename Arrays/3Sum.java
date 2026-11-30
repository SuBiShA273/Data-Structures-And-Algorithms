/*
Problem: 3Sum

You are given an integer array nums.

Return all unique triplets [nums[i], nums[j], nums[k]] such that:
- i != j, i != k, and j != k
- nums[i] + nums[j] + nums[k] == 0

Notice that the solution set must not contain duplicate triplets.

Source: LeetCode Problem #15
https://leetcode.com

Approaches:

1. Brute Force
   - Idea:
     - Use three nested loops to check every possible triplet (i, j, k).
     - Sort each valid triplet and store it in a Set to avoid duplicates.

   - Time Complexity: O(n³ * log(unique triplets))
   - Space Complexity: O(unique triplets)

2. Better
   - Idea:
     - Fix the first element nums[i] and reduce the problem to 2Sum.
     - Use a HashSet to track elements seen between i + 1 and j - 1.
     - Check if target = -(nums[i] + nums[j]) exists in the HashSet.
     - Sort each valid triplet and add it to a Set to eliminate duplicates.

   - Time Complexity: O(n² * log(unique triplets))
   - Space Complexity: O(n) + O(unique triplets)

3. Optimized
   - Idea:
     - Sort the array first.
     - Fix one element nums[i] and skip duplicates when nums[i] == nums[i - 1].
     - Use two pointers (j = i + 1, k = n - 1) to find pairs summing to -nums[i].
     - Skip duplicate elements at j and k after finding a valid triplet.

   - Time Complexity: O(n²)
   - Space Complexity: O(1) auxiliary space (excluding output list)

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force
class ThreeSumBrute {

    public List<List<Integer>> threeSum(int[] nums) {

        int n = nums.length;
        Set<List<Integer>> set = new HashSet<>();

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                for (int k = j + 1; k < n; k++) {

                    if (nums[i] + nums[j] + nums[k] == 0) {
                        List<Integer> triplet = Arrays.asList(nums[i], nums[j], nums[k]);
                        Collections.sort(triplet);
                        set.add(triplet);
                    }
                }
            }
        }

        return new ArrayList<>(set);
    }
}

// Approach 2: Better
class ThreeSumBetter {

    public List<List<Integer>> threeSum(int[] nums) {

        int n = nums.length;
        Set<List<Integer>> resultSet = new HashSet<>();

        for (int i = 0; i < n; i++) {

            Set<Integer> seen = new HashSet<>();

            for (int j = i + 1; j < n; j++) {

                int third = -(nums[i] + nums[j]);

                if (seen.contains(third)) {
                    List<Integer> triplet = Arrays.asList(nums[i], nums[j], third);
                    Collections.sort(triplet);
                    resultSet.add(triplet);
                }

                seen.add(nums[j]);
            }
        }

        return new ArrayList<>(resultSet);
    }
}

// Approach 3: Optimized
class ThreeSumOptimized {

    public List<List<Integer>> threeSum(int[] nums) {

        Arrays.sort(nums);
        int n = nums.length;
        List<List<Integer>> res = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            if (nums[i] > 0) {
                break;
            }

            if (i > 0 && nums[i - 1] == nums[i]) {
                continue;
            }

            int j = i + 1;
            int k = n - 1;

            while (j < k) {

                int sum = nums[i] + nums[j] + nums[k];

                if (sum < 0) {
                    j++;
                } else if (sum > 0) {
                    k--;
                } else {
                    res.add(Arrays.asList(nums[i], nums[j], nums[k]));
                    j++;
                    k--;

                    while (j < k && nums[j - 1] == nums[j]) {
                        j++;
                    }
                    while (j < k && nums[k] == nums[k + 1]) {
                        k--;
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

        int[] nums = {-1, 0, 1, 2, -1, -4};

        ThreeSumBrute brute = new ThreeSumBrute();
        System.out.println("Brute Force Output: " + brute.threeSum(nums)); // [[-1, -1, 2], [-1, 0, 1]]

        ThreeSumBetter better = new ThreeSumBetter();
        System.out.println("Better Output: " + better.threeSum(nums)); // [[-1, -1, 2], [-1, 0, 1]]

        ThreeSumOptimized optimized = new ThreeSumOptimized();
        System.out.println("Optimized Output: " + optimized.threeSum(nums)); // [[-1, -1, 2], [-1, 0, 1]]
    }
}
