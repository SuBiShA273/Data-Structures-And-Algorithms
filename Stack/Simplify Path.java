/*
Problem: Simplify Path

You are given an absolute path for a Unix-style file system,
which always begins with a slash '/'.

Your task is to transform this absolute path into its
simplified canonical path.

Rules:
- A single period '.' represents the current directory.
- A double period '..' represents the previous/parent directory.
- Multiple consecutive slashes '//' are treated as a single slash '/'.
- Any other sequence of periods (like '...') is treated as a valid directory/file name.
- The canonical path must start with a single slash '/' and not end with a trailing '/' (unless it is the root '/').

Source: LeetCode Problem #71
https://leetcode.com

Approaches:

1. Brute Force (Dynamic List / Repeated String Cleaning)
   - Idea:
     - Split the path by '/'.
     - Store valid directory names in an ArrayList.
     - Manually remove the last element on seeing ".." and skip "." or empty strings.
     - Join the remaining elements using string concatenation.

   - Time Complexity: O(n²) (due to string concatenation in a loop)
   - Space Complexity: O(n)

2. Better (Using Stack + StringBuilder)
   - Idea:
     - Split the path by '/'.
     - Use a classic Stack to push directory names and pop when encountering "..".
     - Iterate through the Stack from bottom to top and append with '/' using StringBuilder.

   - Time Complexity: O(n)
   - Space Complexity: O(n)

3. Optimized (Using ArrayDeque / Two-Pointer Style)
   - Idea:
     - Split the path by '/'.
     - Use ArrayDeque (faster than synchronized Stack) as a double-ended queue.
     - Push valid folders to the end (offerLast) and pop from the end (pollLast) on "..".
     - Build the final string cleanly using StringBuilder or String.join().

   - Time Complexity: O(n)
   - Space Complexity: O(n)

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force
class SimplifyPathBrute {

    public String simplifyPath(String path) {

        String[] parts = path.split("/");
        List<String> dirs = new ArrayList<>();

        for (String part : parts) {
            if (part.isEmpty() || part.equals(".")) {
                continue;
            } else if (part.equals("..")) {
                if (!dirs.isEmpty()) {
                    dirs.remove(dirs.size() - 1);
                }
            } else {
                dirs.add(part);
            }
        }

        if (dirs.isEmpty()) {
            return "/";
        }

        // String concatenation creates a new String object every iteration -> O(n^2)
        String result = "";
        for (String dir : dirs) {
            result += "/" + dir;
        }

        return result;
    }
}

// Approach 2: Better
class SimplifyPathBetter {

    public String simplifyPath(String path) {

        Stack<String> stack = new Stack<>();
        String[] parts = path.split("/");

        for (String part : parts) {
            if (part.isEmpty() || part.equals(".")) {
                continue;
            } else if (part.equals("..")) {
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            } else {
                stack.push(part);
            }
        }

        if (stack.isEmpty()) {
            return "/";
        }

        StringBuilder result = new StringBuilder();
        for (String dir : stack) {
            result.append("/").append(dir);
        }

        return result.toString();
    }
}

// Approach 3: Optimized
class SimplifyPathOptimized {

    public String simplifyPath(String path) {

        Deque<String> deque = new ArrayDeque<>();
        String[] parts = path.split("/");

        for (String part : parts) {
            if (part.isEmpty() || part.equals(".")) {
                continue;
            } else if (part.equals("..")) {
                if (!deque.isEmpty()) {
                    deque.pollLast();
                }
            } else {
                deque.offerLast(part);
            }
        }

        if (deque.isEmpty()) {
            return "/";
        }

        StringBuilder result = new StringBuilder();
        while (!deque.isEmpty()) {
            result.append("/").append(deque.pollFirst());
        }

        return result.toString();
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        String path = "/a/./b/../../c/";

        SimplifyPathBrute brute = new SimplifyPathBrute();
        System.out.println("Brute Force Output: " + brute.simplifyPath(path)); // /c

        SimplifyPathBetter better = new SimplifyPathBetter();
        System.out.println("Better Output: " + better.simplifyPath(path)); // /c

        SimplifyPathOptimized optimized = new SimplifyPathOptimized();
        System.out.println("Optimized Output: " + optimized.simplifyPath(path)); // /c
    }
}
