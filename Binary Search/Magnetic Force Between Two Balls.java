/*
Problem: Magnetic Force Between Two Balls

In the universe Earth C-137, Rick discovered a special form of magnetic force
between two balls if they are put in his new invented basket. Rick has n empty
baskets, the ith basket is at position[i]. Morty has m balls and needs to
distribute the balls into the baskets such that the minimum magnetic force
between any two balls is maximum.

Rick stated that magnetic force between two different balls at positions x
and y is |x - y|.

Given the integer array position and the integer m. Return the required force.

Source: LeetCode Problem #1552
https://leetcode.com

Approaches:

1. Brute Force (Backtracking / Combinations)
   - Idea:
     - Sort the basket positions.
     - Generate all possible combinations of placing m balls into n baskets.
     - For each valid placement, find the minimum adjacent distance and track
       the global maximum among all combinations.

   - Time Complexity: O(C(n, m) * m)
   - Space Complexity: O(m) (recursion stack)

2. Better (Sorting + Linear Search on Answer)
   - Idea:
     - Sort the basket positions.
     - The minimum possible force is 1, and the maximum possible force is
       (position[n - 1] - position[0]) / (m - 1).
     - Test every possible force value sequentially from 1 upwards using a
       greedy placement check until placement fails.

   - Time Complexity: O(n log n + n * (maxPos / (m - 1)))
   - Space Complexity: O(1) (excluding sorting space)

3. Optimized (Sorting + Binary Search on Answer)
   - Idea:
     - Sort the basket positions.
     - Since the feasibility function is monotonic (if force X works, any force
       < X also works), apply Binary Search on the answer range [1, maxForce].
     - Greedily place the first ball at position[0] and subsequent balls at the
       first basket that satisfies distance >= mid.

   - Time Complexity: O(n log n + n log(maxPos / (m - 1)))
   - Space Complexity: O(1) (excluding sorting space)

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force (Backtracking / Combinations)
class MagneticForceBrute {

    private int maxForce = 0;

    public int maxDistance(int[] position, int m) {
        Arrays.sort(position);
        maxForce = 0;
        backtrack(position, m, 0, -1, Integer.MAX_VALUE);
        return maxForce;
    }

    private void backtrack(int[] position, int ballsLeft, int index, int prevPos, int currentMinDist) {
        if (ballsLeft == 0) {
            maxForce = Math.max(maxForce, currentMinDist);
            return;
        }
        if (index >= position.length) {
            return;
        }

        // Choice 1: Place a ball at current index
        int nextMinDist = (prevPos == -1) ? currentMinDist : Math.min(currentMinDist, position[index] - prevPos);
        backtrack(position, ballsLeft - 1, index + 1, position[index], nextMinDist);

        // Choice 2: Skip current index
        backtrack(position, ballsLeft, index + 1, prevPos, currentMinDist);
    }
}

// Approach 2: Better (Sorting + Linear Search on Answer)
class MagneticForceBetter {

    public int maxDistance(int[] position, int m) {
        Arrays.sort(position);
        int n = position.length;
        int maxPossibleForce = (position[n - 1] - position[0]) / (m - 1);
        int ans = 1;

        for (int force = 1; force <= maxPossibleForce; force++) {
            if (canPlaceBalls(position, m, force)) {
                ans = force;
            } else {
                break; // Monotonic property: larger forces will also fail
            }
        }

        return ans;
    }

    private boolean canPlaceBalls(int[] position, int m, int minForce) {
        int count = 1;
        int lastPlacedPos = position[0];

        for (int i = 1; i < position.length; i++) {
            if (position[i] - lastPlacedPos >= minForce) {
                count++;
                lastPlacedPos = position[i];
                if (count == m) {
                    return true;
                }
            }
        }
        return false;
    }
}

// Approach 3: Optimized (Sorting + Binary Search on Answer)
class MagneticForceOptimized {

    public int maxDistance(int[] position, int m) {
        Arrays.sort(position);
        int n = position.length;

        int low = 1;
        int high = (position[n - 1] - position[0]) / (m - 1);
        int ans = 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (canPlaceBalls(position, m, mid)) {
                ans = mid;      // Valid force, try to maximize it
                low = mid + 1;
            } else {
                high = mid - 1; // Force too large, reduce search space
            }
        }

        return ans;
    }

    private boolean canPlaceBalls(int[] position, int m, int minForce) {
        int count = 1;
        int lastPlacedPos = position[0];

        for (int i = 1; i < position.length; i++) {
            if (position[i] - lastPlacedPos >= minForce) {
                count++;
                lastPlacedPos = position[i];
                if (count == m) {
                    return true;
                }
            }
        }
        return false;
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        int[] position = {1, 2, 3, 4, 7};
        int m = 3;

        MagneticForceBrute brute = new MagneticForceBrute();
        System.out.println("Brute Force Output: " + brute.maxDistance(position.clone(), m)); // 3

        MagneticForceBetter better = new MagneticForceBetter();
        System.out.println("Better Output: " + better.maxDistance(position.clone(), m)); // 3

        MagneticForceOptimized optimized = new MagneticForceOptimized();
        System.out.println("Optimized Output: " + optimized.maxDistance(position.clone(), m)); // 3
    }
}
