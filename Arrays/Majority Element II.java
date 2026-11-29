/*
Problem: Majority Element II

Given an integer array of size n, find all elements that appear
more than ⌊ n/3 ⌋ times.

Note: At most 2 elements can appear strictly more than n/3 times.

Source: LeetCode Problem #229
https://leetcode.com

Approaches:

1. Brute Force
   - Idea:
     - For each element, count its total occurrences across the array.
     - If count > n / 3 and it is not already in the result list, add it.
     - Stop early if result list already contains 2 elements.

   - Time Complexity: O(n²)
   - Space Complexity: O(1)

2. Better (Hashing)
   - Idea:
     - Use a HashMap to store the frequency of each element in a single pass.
     - Add elements to the result list as soon as their count reaches (n / 3) + 1
       to avoid duplicate entries.

   - Time Complexity: O(n)
   - Space Complexity: O(n)

3. Optimized (Extended Boyer-Moore Voting Algorithm)
   - Idea:
     - Track at most 2 potential candidates (ele1, ele2) and their counts (cnt1, cnt2).
     - Cancel out triplets of distinct elements in the first pass.
     - Verify actual frequencies of the two surviving candidates in a second pass.

   - Time Complexity: O(n)
   - Space Complexity: O(1)

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force
class MajorityElement2Brute {

    public List<Integer> majorityElement(int[] nums) {

        int n = nums.length;
        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            if (ans.size() == 0 || ans.get(0) != nums[i]) {
                int cnt = 0;

                for (int j = 0; j < n; j++) {
                    if (nums[j] == nums[i]) {
                        cnt++;
                    }
                }

                if (cnt > n / 3) {
                    ans.add(nums[i]);
                }
            }

            if (ans.size() == 2) {
                break;
            }
        }

        return ans;
    }
}

// Approach 2: Better (Hashing)
class MajorityElement2Better {

    public List<Integer> majorityElement(int[] nums) {

        int n = nums.length;
        int minThreshold = (n / 3) + 1;
        List<Integer> ans = new ArrayList<>();
        Map<Integer, Integer> freqMap = new HashMap<>();

        for (int num : nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);

            if (freqMap.get(num) == minThreshold) {
                ans.add(num);
            }

            if (ans.size() == 2) {
                break;
            }
        }

        return ans;
    }
}

// Approach 3: Optimized (Extended Boyer-Moore Voting Algorithm)
class MajorityElement2Optimized {

    public List<Integer> majorityElement(int[] nums) {

        int n = nums.length;
        int ele1 = Integer.MIN_VALUE, cnt1 = 0;
        int ele2 = Integer.MIN_VALUE, cnt2 = 0;

        // Pass 1: Find potential candidates
        for (int i = 0; i < n; i++) {
            if (cnt1 == 0 && nums[i] != ele2) {
                ele1 = nums[i];
                cnt1 = 1;
            } else if (cnt2 == 0 && nums[i] != ele1) {
                ele2 = nums[i];
                cnt2 = 1;
            } else if (nums[i] == ele1) {
                cnt1++;
            } else if (nums[i] == ele2) {
                cnt2++;
            } else {
                cnt1--;
                cnt2--;
            }
        }

        // Pass 2: Verify actual frequencies
        cnt1 = 0;
        cnt2 = 0;
        for (int num : nums) {
            if (num == ele1) cnt1++;
            else if (num == ele2) cnt2++;
        }

        List<Integer> ans = new ArrayList<>();
        if (cnt1 > n / 3) ans.add(ele1);
        if (cnt2 > n / 3) ans.add(ele2);

        return ans;
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        int[] nums = {1, 1, 1, 3, 3, 2, 2, 2};

        MajorityElement2Brute brute = new MajorityElement2Brute();
        System.out.println("Brute Force Output: " + brute.majorityElement(nums)); // [1, 2]

        MajorityElement2Better better = new MajorityElement2Better();
        System.out.println("Better Output: " + better.majorityElement(nums)); // [1, 2]

        MajorityElement2Optimized optimized = new MajorityElement2Optimized();
        System.out.println("Optimized Output: " + optimized.majorityElement(nums)); // [1, 2]
    }
}
