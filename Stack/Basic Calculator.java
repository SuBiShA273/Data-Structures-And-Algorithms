/*
Problem: Basic Calculator

Given a string s representing a valid expression, implement a basic calculator to evaluate it, and return the result of the evaluation.

Note: You are not allowed to use any built-in function which evaluates strings as mathematical expressions, such as eval().

Constraints:
- s consists of digits, '+', '-', '(', ')', and ' '.
- '+' is not used as a unary operation (i.e., "+1" and "+(2 + 3)" is invalid).
- '-' could be used as a unary operation (i.e., "-1" and "-(2 + 3)" is valid).

Source: LeetCode Problem #224
https://leetcode.com

Approaches:

1. Brute Force (Iterative String Reduction)
   - Idea:
     - Remove all spaces from the string first.
     - Repeatedly find the innermost pair of parentheses '(' and ')'.
     - Evaluate the flat '+' and '-' expression inside those parentheses.
     - Replace the "(...)" substring with its calculated value and clean up double signs (e.g., "--" -> "+", "+-" -> "-").
     - Once no parentheses remain, evaluate the final flat expression.

   - Time Complexity: O(n²)
   - Space Complexity: O(n)

2. Better (Recursive DFS)
   - Idea:
     - Use a global/shared index pointer to traverse the string from left to right.
     - Whenever '(' is encountered, make a recursive call to evaluate the inner sub-expression.
     - Whenever ')' is encountered, finish adding the last number and return the sub-expression result to the caller.
     - Eliminates string slicing overhead while naturally handling nested brackets via the call stack.

   - Time Complexity: O(n)
   - Space Complexity: O(n) auxiliary recursion stack space

3. Optimized (Single-Pass Iterative Stack)
   - Idea:
     - Traverse the string once from left to right using a Stack to store state.
     - Keep track of running `result`, current `num`, and current `sign` (1 or -1).
     - On '(', push the current `result` and `sign` onto the stack, then reset them for the inner expression.
     - On ')', finish the inner expression, multiply by the popped `sign`, and add to the popped `result`.

   - Time Complexity: O(n)
   - Space Complexity: O(n) auxiliary stack space

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force
class BasicCalculatorBrute {

    public int calculate(String s) {

        s = s.replaceAll(" ", "");

        while (s.contains("(")) {
            int closeIdx = s.indexOf(')');
            int openIdx = s.lastIndexOf('(', closeIdx);

            int innerVal = evalFlat(s.substring(openIdx + 1, closeIdx));

            s = s.substring(0, openIdx) + innerVal + s.substring(closeIdx + 1);
            s = s.replace("--", "+").replace("+-", "-");
        }

        return evalFlat(s);
    }

    private int evalFlat(String expr) {
        int res = 0;
        int num = 0;
        int sign = 1;

        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);

            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            } else if (c == '+' || c == '-') {
                res += sign * num;
                num = 0;
                sign = (c == '+') ? 1 : -1;
            }
        }

        return res + (sign * num);
    }
}

// Approach 2: Better (Recursive DFS)
class BasicCalculatorBetter {

    private int idx;

    public int calculate(String s) {
        idx = 0;
        return helper(s);
    }

    private int helper(String s) {

        int result = 0;
        int num = 0;
        int sign = 1;

        while (idx < s.length()) {
            char c = s.charAt(idx++);

            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            } else if (c == '+') {
                result += sign * num;
                num = 0;
                sign = 1;
            } else if (c == '-') {
                result += sign * num;
                num = 0;
                sign = -1;
            } else if (c == '(') {
                num = helper(s);
            } else if (c == ')') {
                return result + (sign * num);
            }
        }

        return result + (sign * num);
    }
}

// Approach 3: Optimized (Single-Pass Stack)
class BasicCalculatorOptimized {

    public int calculate(String s) {

        Stack<Integer> stack = new Stack<>();
        int result = 0;
        int num = 0;
        int sign = 1;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            } else if (c == '+') {
                result += sign * num;
                num = 0;
                sign = 1;
            } else if (c == '-') {
                result += sign * num;
                num = 0;
                sign = -1;
            } else if (c == '(') {
                stack.push(result);
                stack.push(sign);
                result = 0;
                sign = 1;
            } else if (c == ')') {
                result += sign * num;
                num = 0;
                result *= stack.pop();
                result += stack.pop();
            }
        }

        return result + (sign * num);
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        String s = "(1+(4+5+2)-3)+(6+8)";

        BasicCalculatorBrute brute = new BasicCalculatorBrute();
        System.out.println("Brute Force Output: " + brute.calculate(s)); // 23

        BasicCalculatorBetter better = new BasicCalculatorBetter();
        System.out.println("Better Output: " + better.calculate(s)); // 23

        BasicCalculatorOptimized optimized = new BasicCalculatorOptimized();
        System.out.println("Optimized Output: " + optimized.calculate(s)); // 23
    }
}
