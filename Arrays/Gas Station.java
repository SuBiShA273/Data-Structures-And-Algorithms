/*
Problem: Gas Station

There are n gas stations along a circular route, where the amount of gas at the ith station is gas[i].
You have a car with an unlimited gas tank and it costs cost[i] of gas to travel from the ith station to its next (i + 1)th station.
You begin the journey with an empty tank at one of the gas stations.

Given two integer arrays gas and cost, return the starting gas station's index if you can travel around the circuit once in the clockwise direction, otherwise return -1.
If there exists a solution, it is guaranteed to be unique.

Source: LeetCode Problem #134
https://leetcode.com

Approaches:

1. Brute Force
   - Idea:
     - Try every station `start` from `0` to `n - 1` as the starting point.
     - Simulate moving clockwise for `n` steps using modulo arithmetic `(start + step) % n`.
     - If the tank ever drops below `0`, break early and try the next starting index.
     - If all `n` steps complete with `tank >= 0`, return `start`.

   - Time Complexity: O(n²)
   - Space Complexity: O(1)

2. Better (Prefix Minimum / Lowest Dip)
   - Idea:
     - First check if `totalGas >= totalCost`; if not, no circuit is possible so return `-1`.
     - Track the cumulative net fuel (`surplus`) starting from index `0` across a single pass.
     - Find the index `minIndex` where the cumulative surplus reaches its lowest negative dip.
     - Starting right after that lowest point at `(minIndex + 1) % n` ensures the fuel curve never dips below `0` for the rest of the circle.

   - Time Complexity: O(n)
   - Space Complexity: O(1)

3. Optimized (Single-Pass Greedy Reset)
   - Idea:
     - Maintain `totalSurplus` (to verify overall feasibility) and `currentTank` (fuel from the current candidate `start`).
     - At each station `i`, add `gas[i] - cost[i]` to both `totalSurplus` and `currentTank`.
     - If `currentTank < 0`, no station from `start` through `i` can reach `i + 1`; reset `start = i + 1` and `currentTank = 0`.
     - After the loop, if `totalSurplus >= 0`, return `start`; otherwise return `-1`.

   - Time Complexity: O(n)
   - Space Complexity: O(1)

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force
class GasStationBrute {

    public int canCompleteCircuit(int[] gas, int[] cost) {

        int n = gas.length;

        for (int start = 0; start < n; start++) {

            int tank = 0;
            boolean possible = true;

            for (int step = 0; step < n; step++) {
                int idx = (start + step) % n;
                tank += gas[idx] - cost[idx];

                if (tank < 0) {
                    possible = false;
                    break;
                }
            }

            if (possible) {
                return start;
            }
        }

        return -1;
    }
}

// Approach 2: Better (Prefix Minimum / Lowest Dip)
class GasStationBetter {

    public int canCompleteCircuit(int[] gas, int[] cost) {

        int n = gas.length;
        int totalSurplus = 0;
        int minSurplus = Integer.MAX_VALUE;
        int minIndex = -1;

        for (int i = 0; i < n; i++) {
            totalSurplus += gas[i] - cost[i];

            if (totalSurplus < minSurplus) {
                minSurplus = totalSurplus;
                minIndex = i;
            }
        }

        if (totalSurplus < 0) {
            return -1;
        }

        return (minIndex + 1) % n;
    }
}

// Approach 3: Optimized (Single-Pass Greedy Reset)
class GasStationOptimized {

    public int canCompleteCircuit(int[] gas, int[] cost) {

        int n = gas.length;
        int totalSurplus = 0;
        int currentTank = 0;
        int start = 0;

        for (int i = 0; i < n; i++) {
            int net = gas[i] - cost[i];
            totalSurplus += net;
            currentTank += net;

            if (currentTank < 0) {
                start = i + 1;
                currentTank = 0;
            }
        }

        return totalSurplus >= 0 ? start : -1;
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        int[] gas = {1, 2, 3, 4, 5};
        int[] cost = {3, 4, 5, 1, 2};

        GasStationBrute brute = new GasStationBrute();
        System.out.println("Brute Force Output: " + brute.canCompleteCircuit(gas, cost)); // 3

        GasStationBetter better = new GasStationBetter();
        System.out.println("Better Output: " + better.canCompleteCircuit(gas, cost)); // 3

        GasStationOptimized optimized = new GasStationOptimized();
        System.out.println("Optimized Output: " + optimized.canCompleteCircuit(gas, cost)); // 3
    }
}
