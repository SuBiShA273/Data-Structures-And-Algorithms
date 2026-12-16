/*
Problem: Evaluate Reverse Polish Notation

You are given an array of strings tokens that represents an arithmetic expression in a Reverse Polish Notation.
Evaluate the expression. Return an integer that represents the value of the expression.

Note:
- The valid operators are '+', '-', '*', and '/'.
- Each operand may be an integer or another expression.
- The division between two integers always truncates toward zero.
- There will not be any division by zero.
- The input represents a valid arithmetic expression in a reverse polish notation.
- The answer and all the intermediate calculations can be represented in a 32-bit integer.

Source: LeetCode Problem #150
https://leetcode.com

Approaches:

1. Brute Force (Iterative Array/List Reduction)
   - Idea:
     - Convert the `tokens` array into a dynamic `ArrayList<String>`.
     - Repeatedly scan from left to right to find the first operator (`+`, `-`, `*`, `/`).
     - Evaluate the two preceding elements (`list.get(i - 2)` and `list.get(i - 1)`).
     - Replace the 3-element triplet (`[num1, num2, op]`) with the string result and restart the scan until only 1 element remains.

   - Time Complexity: O(n²) — each reduction requires shifting elements in the list
   - Space Complexity: O(n) — to store the mutable list of tokens

2. Better (Right-to-Left Recursive Evaluation)
   - Idea:
     - In Reverse Polish Notation, the final operator is always at the very end of the array.
     - Maintain a global/shared index pointer starting at `tokens.length - 1`.
     - If the current token is an operator, recursively evaluate the right operand first (`idx--`), then the left operand (`idx--`), and apply the operator.
     - If the current token is a number, parse and return it as the base case.

   - Time Complexity: O(n) — each token is visited once
   - Space Complexity: O(n) — auxiliary recursion call stack space in the worst case (skewed expression)

3. Optimized (Single-Pass Iterative Stack / ArrayDeque)
   - Idea:
     - Traverse the `tokens` array once from left to right using an `ArrayDeque<Integer>` as a stack.
     - Push parsed integers onto the stack.
     - Whenever an operator is encountered, pop the top two elements (`n2` first, then `n1`), compute `n1 op n2`, and push the result back.
     - Using `ArrayDeque` instead of legacy `Stack` avoids synchronization overhead.

   - Time Complexity: O(n)
   - Space Complexity: O(n) auxiliary stack space

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force (Iterative List Reduction)
class EvalRPNBrute {

    public int evalRPN(String[] tokens) {
        List<String> list = new ArrayList<>(Arrays.asList(tokens));

        while (list.size() > 1) {
            for (int i = 0; i < list.size(); i++) {
                String token = list.get(i);

                if (isOperator(token)) {
                    int n1 = Integer.parseInt(list.get(i - 2));
                    int n2 = Integer.parseInt(list.get(i - 1));
                    int res = applyOp(n1, n2, token);

                    // Replace the triplet [n1, n2, op] with the calculated result
                    list.set(i - 2, String.valueOf(res));
                    list.remove(i);     // Remove operator
                    list.remove(i - 1); // Remove n2
                    break;
                }
            }
        }

        return Integer.parseInt(list.get(0));
    }

    private boolean isOperator(String s) {
        return s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/");
    }

    private int applyOp(int n1, int n2, String op) {
        return switch (op) {
            case "+" -> n1 + n2;
            case "-" -> n1 - n2;
            case "*" -> n1 * n2;
            case "/" -> n1 / n2;
            default -> 0;
        };
    }
}

// Approach 2: Better (Right-to-Left Recursive DFS)
class EvalRPNBetter {

    private int idx;

    public int evalRPN(String[] tokens) {
        idx = tokens.length - 1;
        return helper(tokens);
    }

    private int helper(String[] tokens) {
        String token = tokens[idx--];

        if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
            // Note: Moving right-to-left means the right operand (n2) appears before the left operand (n1)
            int n2 = helper(tokens);
            int n1 = helper(tokens);

            return switch (token) {
                case "+" -> n1 + n2;
                case "-" -> n1 - n2;
                case "*" -> n1 * n2;
                case "/" -> n1 / n2;
                default -> 0;
            };
        }

        return Integer.parseInt(token);
    }
}

// Approach 3: Optimized (Single-Pass Iterative Stack)
class EvalRPNOptimized {

    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();

        for (String s : tokens) {
            switch (s) {
                case "+" -> stack.push(stack.pop() + stack.pop());
                case "*" -> stack.push(stack.pop() * stack.pop());
                case "-" -> {
                    int n2 = stack.pop();
                    int n1 = stack.pop();
                    stack.push(n1 - n2);
                }
                case "/" -> {
                    int n2 = stack.pop();
                    int n1 = stack.pop();
                    stack.push(n1 / n2);
                }
                default -> stack.push(Integer.parseInt(s));
            }
        }

        return stack.pop();
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        String[] tokens = {"10", "6", "9", "3", "+", "-11", "*", "/", "*", "17", "+", "5", "+"};

        EvalRPNBrute brute = new EvalRPNBrute();
        System.out.println("Brute Force Output: " + brute.evalRPN(tokens)); // 22

        EvalRPNBetter better = new EvalRPNBetter();
        System.out.println("Better Output: " + better.evalRPN(tokens)); // 22

        EvalRPNOptimized optimized = new EvalRPNOptimized();
        System.out.println("Optimized Output: " + optimized.evalRPN(tokens)); // 22
    }
}
