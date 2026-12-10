/*
Problem: Average of Levels in Binary Tree

Given the root of a binary tree, return the average value of the nodes on each level in the form of an array. Answers within 10^-5 of the actual answer will be accepted.

Constraints:
- The number of nodes in the tree is in the range [1, 10^4].
- -2^31 <= Node.val <= 2^31 - 1

Source: LeetCode Problem #637
https://leetcode.com

Approaches:

1. Brute Force (Height Calculation + Level-by-Level DFS)
   - Idea:
     - First, compute the total height `h` of the binary tree recursively.
     - Loop through each level `i` from `0` to `h - 1`.
     - For each level, run a separate DFS from the root to sum all node values at depth `i` and count how many nodes exist at that depth.
     - Compute `sum / count` for each level.

   - Time Complexity: O(n * h), which becomes O(n²) in a skewed tree
   - Space Complexity: O(h) recursion stack space

2. Better (Single-Pass DFS with Level Lists)
   - Idea:
     - Perform a single DFS traversal while passing the current `level` down the recursion tree.
     - Maintain two lists: `sums` (storing the running sum of each level as a `Double`) and `counts` (storing the node count of each level).
     - After the traversal finishes, divide `sums.get(i) / counts.get(i)` for each level.

   - Time Complexity: O(n)
   - Space Complexity: O(h) recursion stack space + O(h) auxiliary lists

3. Optimized (Level-Order Traversal / BFS using Queue)
   - Idea:
     - Use a `Queue` to traverse the tree level by level from top to bottom.
     - At the start of each level, record `size = queue.size()`.
     - Pop all `size` nodes of the current level, accumulate their values into a `double` (or `long`) sum to prevent integer overflow, and push their non-null left and right children into the queue.
     - Divide `levelSum / size` and add it directly to the result list.

   - Time Complexity: O(n)
   - Space Complexity: O(w), where `w` is the maximum width of the tree (up to O(n/2) in a complete tree)

   - Most Interview Preferred ✅
*/

import java.util.*;

// Definition for a binary tree node
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

// Approach 1: Brute Force
class AverageOfLevelsBrute {

    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> res = new ArrayList<>();
        int h = getHeight(root);

        for (int level = 0; level < h; level++) {
            double[] sumAndCount = new double[2]; // [0] = sum, [1] = count
            collectLevel(root, level, sumAndCount);
            res.add(sumAndCount[0] / sumAndCount[1]);
        }

        return res;
    }

    private int getHeight(TreeNode node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(getHeight(node.left), getHeight(node.right));
    }

    private void collectLevel(TreeNode node, int level, double[] sumAndCount) {
        if (node == null) {
            return;
        }
        if (level == 0) {
            sumAndCount[0] += node.val;
            sumAndCount[1] += 1;
            return;
        }
        collectLevel(node.left, level - 1, sumAndCount);
        collectLevel(node.right, level - 1, sumAndCount);
    }
}

// Approach 2: Better (Single-Pass DFS)
class AverageOfLevelsBetter {

    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> sums = new ArrayList<>();
        List<Integer> counts = new ArrayList<>();

        dfs(root, 0, sums, counts);

        List<Double> res = new ArrayList<>();
        for (int i = 0; i < sums.size(); i++) {
            res.add(sums.get(i) / counts.get(i));
        }

        return res;
    }

    private void dfs(TreeNode node, int level, List<Double> sums, List<Integer> counts) {
        if (node == null) {
            return;
        }

        if (level == sums.size()) {
            sums.add((double) node.val);
            counts.add(1);
        } else {
            sums.set(level, sums.get(level) + node.val);
            counts.set(level, counts.get(level) + 1);
        }

        dfs(node.left, level + 1, sums, counts);
        dfs(node.right, level + 1, sums, counts);
    }
}

// Approach 3: Optimized (BFS / Level-Order Traversal)
class AverageOfLevelsOptimized {

    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> res = new ArrayList<>();
        if (root == null) {
            return res;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int size = queue.size();
            double levelSum = 0;

            for (int i = 0; i < size; i++) {
                TreeNode curr = queue.poll();
                levelSum += curr.val;

                if (curr.left != null) {
                    queue.offer(curr.left);
                }
                if (curr.right != null) {
                    queue.offer(curr.right);
                }
            }

            res.add(levelSum / size);
        }

        return res;
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        // Tree: [3, 9, 20, null, null, 15, 7]
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20, new TreeNode(15), new TreeNode(7));

        AverageOfLevelsBrute brute = new AverageOfLevelsBrute();
        System.out.println("Brute Force Output: " + brute.averageOfLevels(root)); // [3.0, 14.5, 11.0]

        AverageOfLevelsBetter better = new AverageOfLevelsBetter();
        System.out.println("Better Output: " + better.averageOfLevels(root)); // [3.0, 14.5, 11.0]

        AverageOfLevelsOptimized optimized = new AverageOfLevelsOptimized();
        System.out.println("Optimized Output: " + optimized.averageOfLevels(root)); // [3.0, 14.5, 11.0]
    }
}
