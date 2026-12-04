/*
Problem: Merge Intervals

Given an array of intervals where intervals[i] = [start_i, end_i], merge all overlapping intervals, and return an array of the non-overlapping intervals that cover all the intervals in the input.

Source: LeetCode Problem #56
https://leetcode.com

Approaches:

1. Brute Force (Graph / Connected Components)
   - Idea:
     - Treat each interval as a node in an undirected graph.
     - Draw an edge between two intervals if they overlap.
     - Find all connected components using BFS/DFS and merge each component by taking the minimum start and maximum end.

   - Time Complexity: O(n²) to build the overlap graph and traverse it
   - Space Complexity: O(n²) for the adjacency list in the worst case

2. Better (Sort + Nested Forward Scan)
   - Idea:
     - Sort the intervals by their starting times.
     - Pick an interval and scan forward through subsequent intervals as long as they overlap (`nextStart <= currentEnd`), updating `currentEnd = Math.max(currentEnd, nextEnd)`.
     - Once a non-overlapping interval is found, save the merged interval and jump the outer loop index.

   - Time Complexity: O(n log n) for sorting + O(n) single pass across both loops -> O(n log n)
   - Space Complexity: O(n) for storing the merged result

3. Optimized (Sort + Single Linear Pass)
   - Idea:
     - Sort the intervals based on their start times (`a[0] - b[0]`).
     - Maintain a `merged` list and add the first interval to it.
     - Iterate through the remaining intervals: if the current interval overlaps with the last interval in `merged`, update the end time of the last interval; otherwise, append the current interval.

   - Time Complexity: O(n log n) due to sorting
   - Space Complexity: O(log n) to O(n) for sorting stack space (excluding output list)

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force (Connected Components)
class MergeIntervalsBrute {

    private boolean overlap(int[] a, int[] b) {
        return a[0] <= b[1] && b[0] <= a[1];
    }

    public int[][] merge(int[][] intervals) {

        int n = intervals.length;
        Map<Integer, List<Integer>> graph = new HashMap<>();

        for (int i = 0; i < n; i++) {
            graph.put(i, new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (overlap(intervals[i], intervals[j])) {
                    graph.get(i).add(j);
                    graph.get(j).add(i);
                }
            }
        }

        boolean[] visited = new boolean[n];
        List<int[]> merged = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                int minStart = intervals[i][0];
                int maxEnd = intervals[i][1];

                Queue<Integer> queue = new LinkedList<>();
                queue.offer(i);
                visited[i] = true;

                while (!queue.isEmpty()) {
                    int curr = queue.poll();
                    minStart = Math.min(minStart, intervals[curr][0]);
                    maxEnd = Math.max(maxEnd, intervals[curr][1]);

                    for (int neighbor : graph.get(curr)) {
                        if (!visited[neighbor]) {
                            visited[neighbor] = true;
                            queue.offer(neighbor);
                        }
                    }
                }

                merged.add(new int[]{minStart, maxEnd});
            }
        }

        return merged.toArray(new int[merged.size()][]);
    }
}

// Approach 2: Better (Sort + Nested Forward Scan)
class MergeIntervalsBetter {

    public int[][] merge(int[][] intervals) {

        int n = intervals.length;
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> res = new ArrayList<>();
        int i = 0;

        while (i < n) {
            int start = intervals[i][0];
            int end = intervals[i][1];
            int j = i + 1;

            while (j < n && intervals[j][0] <= end) {
                end = Math.max(end, intervals[j][1]);
                j++;
            }

            res.add(new int[]{start, end});
            i = j;
        }

        return res.toArray(new int[res.size()][]);
    }
}

// Approach 3: Optimized (Sort + Single Linear Pass)
class MergeIntervalsOptimized {

    public int[][] merge(int[][] intervals) {

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> merged = new ArrayList<>();

        for (int[] interval : intervals) {

            if (merged.isEmpty() || merged.get(merged.size() - 1)[1] < interval[0]) {
                merged.add(interval);
            } else {
                merged.get(merged.size() - 1)[1] = Math.max(merged.get(merged.size() - 1)[1], interval[1]);
            }
        }

        return merged.toArray(new int[merged.size()][]);
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        int[][] intervals1 = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        MergeIntervalsBrute brute = new MergeIntervalsBrute();
        System.out.println("Brute Force Output: " + Arrays.deepToString(brute.merge(intervals1))); // [[1, 6], [8, 10], [15, 18]]

        int[][] intervals2 = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        MergeIntervalsBetter better = new MergeIntervalsBetter();
        System.out.println("Better Output: " + Arrays.deepToString(better.merge(intervals2))); // [[1, 6], [8, 10], [15, 18]]

        int[][] intervals3 = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        MergeIntervalsOptimized optimized = new MergeIntervalsOptimized();
        System.out.println("Optimized Output: " + Arrays.deepToString(optimized.merge(intervals3))); // [[1, 6], [8, 10], [15, 18]]
    }
}
