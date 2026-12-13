/*
Problem: Sum Root to Leaf Numbers

You are given the root of a binary tree containing digits from 0 to 9 only.
Each root-to-leaf path in the tree represents a number.
- For example, the root-to-leaf path 1 -> 2 -> 3 represents the number 123.

Return the total sum of all root-to-leaf numbers. Test cases are generated so that the answer will fit in a 32-bit integer.

Constraints:
- The number of nodes in the tree is in the range.
- 0 <= Node.val <= 9
- The depth of the tree will not exceed 10.

Source: LeetCode Problem #129
https://leetcode.com

Approaches:

1. Brute Force (Collect All Root-to-Leaf Paths as Strings)
   - Idea:
     - Traverse the tree using DFS while building a string (or list of digits) representing the current path from the root.
     - Whenever a leaf node (`left == null && right == null`) is reached, store the completed path string in a list.
     - After the traversal finishes, iterate through all collected path strings, parse each into an integer (`Integer.parseInt`), and accumulate the total sum.

   - Time Complexity: O(n * h), where `n` is the number of nodes and `h` is the tree height (string concatenation/copying at each node takes up to O(h))
   - Space Complexity: O(n * h) to store all path strings and O(h) recursion stack space

2. Better (Iterative Level-Order Traversal / BFS with Pair Tracking)
   - Idea:
     - Use a `Queue` (or two synchronized queues) to traverse the tree level by level while pairing each `TreeNode` with the running number formed up to that node.
     - Pop the current node and its running `currentSum`.
     - If it is a leaf node, add `currentSum` to `totalSum`.
     - Otherwise, push non-null left and right children into the queue along with `currentSum * 10 + child.val`.

   - Time Complexity: O(n), as every node is visited once
   - Space Complexity: O(w), where `w` is the maximum width of the tree (up to O(n/2) in a complete binary tree)

3. Optimized (Preorder DFS Passing Running Number)
   - Idea:
     - Perform a single preorder DFS traversal while passing the running integer `currentSum` down as a primitive parameter.
     - At each node, update `currentSum = currentSum * 10 + node.val`.
     - If the node is a leaf (`left == null && right == null`), return `currentSum`.
     - Otherwise, recursively return the sum of the left and right subtrees. Because primitives are passed by value, no manual backtracking or extra memory is needed.

   - Time Complexity: O(n), as every node is visited once
   - Space Complexity: O(h) recursion stack space, where `h` is the height of the tree (O(log n) for balanced, O(n) for skewed)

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

// Approach 1: Brute Force (Collect Path Strings)
class SumRootToLeafBrute {

    public int sumNumbers(TreeNode root) {
        List<String> paths = new ArrayList<>();
        collectPaths(root, "", paths);

        int totalSum = 0;
        for (String path : paths) {
            totalSum += Integer.parseInt(path);
        }

        return totalSum;
    }

    private void collectPaths(TreeNode node, String currentPath, List<String> paths) {
        if (node == null) {
            return;
        }

        currentPath += node.val;

        if (node.left == null && node.right == null) {
            paths.add(currentPath);
            return;
        }

        collectPaths(node.left, currentPath, paths);
        collectPaths(node.right, currentPath, paths);
    }
}

// Approach 2: Better (Iterative BFS with Synchronized Queues)
class SumRootToLeafBetter {

    public int sumNumbers(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int totalSum = 0;
        Queue<TreeNode> nodeQueue = new LinkedList<>();
        Queue<Integer> sumQueue = new LinkedList<>();

        nodeQueue.offer(root);
        sumQueue.offer(root.val);

        while (!nodeQueue.isEmpty()) {
            TreeNode curr = nodeQueue.poll();
            int currSum = sumQueue.poll();

            if (curr.left == null && curr.right == null) {
                totalSum += currSum;
            }

            if (curr.left != null) {
                nodeQueue.offer(curr.left);
                sumQueue.offer(currSum * 10 + curr.left.val);
            }

            if (curr.right != null) {
                nodeQueue.offer(curr.right);
                sumQueue.offer(currSum * 10 + curr.right.val);
            }
        }

        return totalSum;
    }
}

// Approach 3: Optimized (Preorder DFS)
class SumRootToLeafOptimized {

    public int sumNumbers(TreeNode root) {
        return dfs(root, 0);
    }

    private int dfs(TreeNode node, int currentSum) {
        if (node == null) {
            return 0;
        }

        currentSum = currentSum * 10 + node.val;

        if (node.left == null && node.right == null) {
            return currentSum;
        }

        return dfs(node.left, currentSum) + dfs(node.right, currentSum);
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        // Tree: [4, 9, 0, 5, 1]
        // Paths: 4->9->5 (495) + 4->9->1 (491) + 4->0 (40) = 1026
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(9, new TreeNode(5), new TreeNode(1));
        root.right = new TreeNode(0);

        SumRootToLeafBrute brute = new SumRootToLeafBrute();
        System.out.println("Brute Force Output: " + brute.sumNumbers(root)); // 1026

        SumRootToLeafBetter better = new SumRootToLeafBetter();
        System.out.println("Better Output: " + better.sumNumbers(root)); // 1026

        SumRootToLeafOptimized optimized = new SumRootToLeafOptimized();
        System.out.println("Optimized Output: " + optimized.sumNumbers(root)); // 1026
    }
}
