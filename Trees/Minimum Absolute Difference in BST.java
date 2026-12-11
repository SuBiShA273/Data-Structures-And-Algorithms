/*
Problem: Given the root of a Binary Search Tree (BST), return the minimum absolute difference 
between the values of any two different nodes in the tree.

Source: LeetCode Problem #530 → https://leetcode.com

Approaches:
1. Brute Force (Collect All & Compare All Pairs)
   - Idea:
     - Traverse the tree (DFS/BFS) and store all node values in a list.
     - Compare every pair of values (i, j) to find the minimum absolute difference.
   - Time Complexity: O(n^2) (nested loop over all n node values).
   - Space Complexity: O(n) (to store all node values + recursion stack).

2. Better Approach (In-Order Traversal + List)
   - Idea:
     - Perform an in-order traversal (Left → Node → Right) to store values in a sorted list.
     - Iterate through adjacent elements in the sorted list to find the minimum difference.
   - Time Complexity: O(n) (one traversal + one linear scan).
   - Space Complexity: O(n) (to store the list of n values + recursion stack).

3. Optimal Approach (In-Order Traversal Without Extra List)
   - Idea:
     - Since in-order traversal visits BST nodes in ascending order, we only need to compare 
       each node with the immediately preceding node (`prev`).
     - Track `prev` and update `minDiff` on the fly during traversal.
   - Time Complexity: O(n) (each node is visited once).
   - Space Complexity: O(h) (recursion stack, where h is tree height: O(log n) balanced, O(n) skewed).
*/

import java.util.*;

// Definition for a binary tree node.
class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int x) { val = x; }
}

// Approach 1: Brute Force
class MinDiffBSTBrute {
    public int getMinimumDifference(TreeNode root) {
        List<Integer> values = new ArrayList<>();
        collectValues(root, values);
        
        int minDiff = Integer.MAX_VALUE;
        for (int i = 0; i < values.size(); i++) {
            for (int j = i + 1; j < values.size(); j++) {
                minDiff = Math.min(minDiff, Math.abs(values.get(i) - values.get(j)));
            }
        }
        return minDiff;
    }

    private void collectValues(TreeNode node, List<Integer> values) {
        if (node == null) return;
        values.add(node.val);
        collectValues(node.left, values);
        collectValues(node.right, values);
    }
}

// Approach 2: Better Approach (In-Order + List)
class MinDiffBSTBetter {
    public int getMinimumDifference(TreeNode root) {
        List<Integer> sortedValues = new ArrayList<>();
        inorder(root, sortedValues);
        
        int minDiff = Integer.MAX_VALUE;
        for (int i = 1; i < sortedValues.size(); i++) {
            minDiff = Math.min(minDiff, sortedValues.get(i) - sortedValues.get(i - 1));
        }
        return minDiff;
    }

    private void inorder(TreeNode node, List<Integer> list) {
        if (node == null) return;
        inorder(node.left, list);
        list.add(node.val);
        inorder(node.right, list);
    }
}

// Approach 3: Optimal (In-Order with prev pointer)
class MinDiffBSTOptimal {
    private Integer prev;
    private int minDiff;

    public int getMinimumDifference(TreeNode root) {
        prev = null;
        minDiff = Integer.MAX_VALUE;
        inorder(root);
        return minDiff;
    }

    private void inorder(TreeNode node) {
        if (node == null) return;
        
        inorder(node.left);
        
        if (prev != null) {
            minDiff = Math.min(minDiff, node.val - prev);
        }
        prev = node.val;
        
        inorder(node.right);
    }
}

// Driver class
public class Main {
    public static void main(String[] args) {
        // Construct sample BST: [4,2,6,1,3]
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(6);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);

        // Test Brute Force
        MinDiffBSTBrute brute = new MinDiffBSTBrute();
        System.out.println("Brute Force Result: " + brute.getMinimumDifference(root)); // 1

        // Test Better Approach
        MinDiffBSTBetter better = new MinDiffBSTBetter();
        System.out.println("Better Approach Result: " + better.getMinimumDifference(root)); // 1

        // Test Optimal Approach
        MinDiffBSTOptimal opt = new MinDiffBSTOptimal();
        System.out.println("Optimal Result: " + opt.getMinimumDifference(root)); // 1
    }
}
