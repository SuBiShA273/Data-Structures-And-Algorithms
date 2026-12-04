/*
Problem: Implement Trie (Prefix Tree)

A trie (pronounced as "try") or prefix tree is a tree data structure used to efficiently store and retrieve keys in a dataset of strings.

Implement the Trie class:
- Trie() Initializes the trie object.
- void insert(String word) Inserts the string word into the trie.
- boolean search(String word) Returns true if the string word is in the trie (i.e., was inserted before), and false otherwise.
- boolean startsWith(String prefix) Returns true if there is a previously inserted string word that has the prefix prefix, and false otherwise.

Constraints:
- word and prefix consist only of lowercase English letters.

Source: LeetCode Problem #208
https://leetcode.com

Approaches:

1. Brute Force (Using ArrayList / HashSet)
   - Idea:
     - Store all inserted words in a simple list or set.
     - For `search(word)`, check if the exact word exists in the collection.
     - For `startsWith(prefix)`, iterate through every stored word and check if any word starts with the given prefix.

   - Time Complexity:
     - insert: O(1)
     - search: O(1) with HashSet, O(N * L) with ArrayList
     - startsWith: O(N * L) where N is the number of words and L is the length of the prefix
   - Space Complexity: O(N * M) where M is the average word length

2. Better (Trie using HashMap for Children)
   - Idea:
     - Build a tree where each node holds a `HashMap<Character, TrieNode>` for its children and an `isEnd` boolean flag.
     - This saves memory when the character set is large or sparse, as pointers are only allocated for existing characters.

   - Time Complexity:
     - insert: O(L)
     - search: O(L)
     - startsWith: O(L) where L is the length of the word/prefix
   - Space Complexity: O(N * M) in the worst case, though much tighter in practice for sparse tries

3. Optimized (Trie using Fixed Array of Size 26)
   - Idea:
     - Since characters are strictly lowercase English letters ('a' to 'z'), use a fixed-size array `TrieNode[26]` at each node instead of a HashMap.
     - Map each character using `ch - 'a'` for direct O(1) index access without hashing overhead or autoboxing.

   - Time Complexity:
     - insert: O(L)
     - search: O(L)
     - startsWith: O(L) where L is the length of the word/prefix
   - Space Complexity: O(N * M * 26) -> O(N * M)

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force
class TrieBrute {

    private Set<String> words;

    public TrieBrute() {
        words = new HashSet<>();
    }

    public void insert(String word) {
        words.add(word);
    }

    public boolean search(String word) {
        return words.contains(word);
    }

    public boolean startsWith(String prefix) {
        for (String word : words) {
            if (word.startsWith(prefix)) {
                return true;
            }
        }
        return false;
    }
}

// Approach 2: Better (HashMap-based Trie)
class TrieBetter {

    private static class Node {
        Map<Character, Node> children = new HashMap<>();
        boolean isEnd = false;
    }

    private final Node root;

    public TrieBetter() {
        root = new Node();
    }

    public void insert(String word) {
        Node curr = root;
        for (char ch : word.toCharArray()) {
            curr.children.putIfAbsent(ch, new Node());
            curr = curr.children.get(ch);
        }
        curr.isEnd = true;
    }

    public boolean search(String word) {
        Node node = findNode(word);
        return node != null && node.isEnd;
    }

    public boolean startsWith(String prefix) {
        return findNode(prefix) != null;
    }

    private Node findNode(String str) {
        Node curr = root;
        for (char ch : str.toCharArray()) {
            if (!curr.children.containsKey(ch)) {
                return null;
            }
            curr = curr.children.get(ch);
        }
        return curr;
    }
}

// Approach 3: Optimized (Array-based Trie)
class TrieOptimized {

    private static class Node {
        Node[] children = new Node[26];
        boolean isEnd = false;
    }

    private final Node root;

    public TrieOptimized() {
        root = new Node();
    }

    public void insert(String word) {
        Node curr = root;
        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                curr.children[idx] = new Node();
            }
            curr = curr.children[idx];
        }
        curr.isEnd = true;
    }

    public boolean search(String word) {
        Node node = findNode(word);
        return node != null && node.isEnd;
    }

    public boolean startsWith(String prefix) {
        return findNode(prefix) != null;
    }

    private Node findNode(String str) {
        Node curr = root;
        for (int i = 0; i < str.length(); i++) {
            int idx = str.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                return null;
            }
            curr = curr.children[idx];
        }
        return curr;
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        // Approach 1: Brute Force
        TrieBrute brute = new TrieBrute();
        brute.insert("apple");
        System.out.println("Brute Force Output:");
        System.out.println("search(\"apple\"): " + brute.search("apple"));       // true
        System.out.println("search(\"app\"): " + brute.search("app"));           // false
        System.out.println("startsWith(\"app\"): " + brute.startsWith("app"));   // true
        brute.insert("app");
        System.out.println("search(\"app\"): " + brute.search("app"));           // true
        System.out.println();

        // Approach 2: Better
        TrieBetter better = new TrieBetter();
        better.insert("apple");
        System.out.println("Better Output:");
        System.out.println("search(\"apple\"): " + better.search("apple"));     // true
        System.out.println("search(\"app\"): " + better.search("app"));         // false
        System.out.println("startsWith(\"app\"): " + better.startsWith("app")); // true
        better.insert("app");
        System.out.println("search(\"app\"): " + better.search("app"));         // true
        System.out.println();

        // Approach 3: Optimized
        TrieOptimized optimized = new TrieOptimized();
        optimized.insert("apple");
        System.out.println("Optimized Output:");
        System.out.println("search(\"apple\"): " + optimized.search("apple"));     // true
        System.out.println("search(\"app\"): " + optimized.search("app"));         // false
        System.out.println("startsWith(\"app\"): " + optimized.startsWith("app")); // true
        optimized.insert("app");
        System.out.println("search(\"app\"): " + optimized.search("app"));         // true
    }
}
