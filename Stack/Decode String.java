/*
Problem: Decode String

Given an encoded string, return its decoded string.

The encoding rule is: k[encoded_string], where the encoded_string
inside the square brackets is being repeated exactly k times.
Note that k is guaranteed to be a positive integer.

You may assume that the input string is always valid; there are
no extra white spaces, square brackets are well-formed, etc.

Source: LeetCode Problem #394
https://leetcode.com

Approaches:

1. Brute Force (Iterative Innermost Bracket Replacement)
   - Idea:
     - Repeatedly scan the string for the innermost '[' and its matching ']'.
     - Extract the substring inside the brackets and the number k right before '['.
     - Replace "k[substring]" with the repeated substring until no brackets remain.

   - Time Complexity: O(maxK * n) — string concatenation and repeated scanning take extra overhead.
   - Space Complexity: O(maxK * n) — stores the expanding decoded string.

2. Better (Recursion / DFS with Global Index)
   - Idea:
     - Use a shared pointer/index across recursive calls to traverse the string once.
     - When encountering a digit, parse the full multiplier k.
     - When encountering '[', make a recursive call to decode the inner block and append it k times.
     - When encountering ']', return the built string for the current frame.

   - Time Complexity: O(maxK * n) — each character is visited once, plus time to build the output.
   - Space Complexity: O(n) — recursion call stack depth proportional to bracket nesting.

3. Optimized (Two Stacks — Counts & StringBuilders)
   - Idea:
     - Maintain two stacks: one for repeat counts (countStack) and one for previous string states (stringStack).
     - Build the current string using a StringBuilder.
     - On '[': push current k and current StringBuilder onto their respective stacks, then reset both.
     - On ']': pop k and previous StringBuilder, then append the current string k times to the previous one.

   - Time Complexity: O(maxK * n) — linear traversal with optimal StringBuilder appends.
   - Space Complexity: O(n) — explicit stack space bounded by nesting depth (avoids recursion stack overflow).

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force (Repeated Innermost Bracket Expansion)
class DecodeStringBrute {

    public String decodeString(String s) {

        String current = s;

        while (current.contains("[")) {

            int closeIdx = current.indexOf(']');
            int openIdx = current.lastIndexOf('[', closeIdx);

            // Extract the substring inside the innermost brackets
            String sub = current.substring(openIdx + 1, closeIdx);

            // Find the start of the multiplier number k before '['
            int kStart = openIdx - 1;
            while (kStart >= 0 && Character.isDigit(current.charAt(kStart))) {
                kStart--;
            }
            kStart++;

            int k = Integer.parseInt(current.substring(kStart, openIdx));

            // Repeat the substring k times
            StringBuilder repeated = new StringBuilder();
            for (int i = 0; i < k; i++) {
                repeated.append(sub);
            }

            // Replace k[sub] with the expanded string
            current = current.substring(0, kStart) + repeated.toString() + current.substring(closeIdx + 1);
        }

        return current;
    }
}

// Approach 2: Better (Recursion / DFS with Index Pointer)
class DecodeStringBetter {

    private int index = 0;

    public String decodeString(String s) {
        index = 0; // Reset index for fresh calls
        return decode(s);
    }

    private String decode(String s) {

        StringBuilder result = new StringBuilder();
        int k = 0;

        while (index < s.length()) {

            char ch = s.charAt(index);

            if (Character.isDigit(ch)) {
                k = k * 10 + (ch - '0');
                index++;
            } else if (ch == '[') {
                index++; // Skip '['
                String decodedInner = decode(s);
                while (k > 0) {
                    result.append(decodedInner);
                    k--;
                }
            } else if (ch == ']') {
                index++; // Skip ']'
                return result.toString();
            } else {
                result.append(ch);
                index++;
            }
        }

        return result.toString();
    }
}

// Approach 3: Optimized (Two Stacks)
class DecodeStringOptimized {

    public String decodeString(String s) {

        Stack<Integer> countStack = new Stack<>();
        Stack<StringBuilder> stringStack = new Stack<>();

        StringBuilder currentString = new StringBuilder();
        int k = 0;

        for (char ch : s.toCharArray()) {

            if (Character.isDigit(ch)) {
                k = k * 10 + (ch - '0');
            } else if (ch == '[') {
                // Save current state to stacks
                countStack.push(k);
                stringStack.push(currentString);

                // Reset for the new inner block
                currentString = new StringBuilder();
                k = 0;
            } else if (ch == ']') {
                int repeatTimes = countStack.pop();
                StringBuilder decodedString = stringStack.pop();

                // Append current inner string repeatTimes to the outer string
                for (int i = 0; i < repeatTimes; i++) {
                    decodedString.append(currentString);
                }

                currentString = decodedString;
            } else {
                currentString.append(ch);
            }
        }

        return currentString.toString();
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        String s1 = "3[a]2[bc]";
        String s2 = "3[a2[c]]";

        DecodeStringBrute brute = new DecodeStringBrute();
        System.out.println("Brute Force Output (s1): " + brute.decodeString(s1)); // aaabcbc
        System.out.println("Brute Force Output (s2): " + brute.decodeString(s2)); // accaccacc

        DecodeStringBetter better = new DecodeStringBetter();
        System.out.println("Better Output (s1): " + better.decodeString(s1)); // aaabcbc
        System.out.println("Better Output (s2): " + better.decodeString(s2)); // accaccacc

        DecodeStringOptimized optimized = new DecodeStringOptimized();
        System.out.println("Optimized Output (s1): " + optimized.decodeString(s1)); // aaabcbc
        System.out.println("Optimized Output (s2): " + optimized.decodeString(s2)); // accaccacc
    }
}
