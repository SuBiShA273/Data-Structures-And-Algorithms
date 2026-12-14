/*
Problem: Given an m x n matrix board containing 'X' and 'O', capture all regions
that are 4-directionally surrounded by 'X'.

A region is captured by flipping all 'O's into 'X's in that surrounded region.
Regions connected to the border cannot be surrounded and must remain 'O'.

Source: LeetCode Problem #130 → https://leetcode.com

Approaches:
1. Approach 1 (Boundary BFS)
   - Idea:
     - Find all 'O' cells located on the four borders of the grid.
     - Push them into a Queue and run BFS to mark all connected 'O' cells with '#'.
     - Traverse the entire matrix: flip remaining 'O's to 'X' and restore '#'s back to 'O'.
   - Time Complexity: O(M * N)
   - Space Complexity: O(M * N) (for the BFS queue in the worst case)

2. Optimal (Boundary DFS - In-Place)
   - Idea:
     - Traverse the four borders of the board.
     - Whenever an 'O' is encountered, trigger DFS to mark it and all connected 'O's as '#'.
     - Traverse the entire matrix: flip remaining unvisited 'O's to 'X' and revert '#'s back to 'O'.
   - Time Complexity: O(M * N)
   - Space Complexity: O(M * N) (recursion call stack in the worst case; O(1) auxiliary heap space)
*/

import java.util.*;

// --------------------------------------------------
// Approach 1 : Boundary BFS
// --------------------------------------------------
class BoundaryBFS {

    int[] dr = {0, 1, 0, -1};
    int[] dc = {1, 0, -1, 0};

    public void solve(char[][] board) {

        if (board == null || board.length == 0) return;

        int n = board.length;
        int m = board[0].length;
        Queue<int[]> queue = new LinkedList<>();

        // Add border 'O's from first and last columns
        for (int i = 0; i < n; i++) {
            if (board[i][0] == 'O') {
                board[i][0] = '#';
                queue.offer(new int[]{i, 0});
            }
            if (board[i][m - 1] == 'O') {
                board[i][m - 1] = '#';
                queue.offer(new int[]{i, m - 1});
            }
        }

        // Add border 'O's from first and last rows
        for (int j = 0; j < m; j++) {
            if (board[0][j] == 'O') {
                board[0][j] = '#';
                queue.offer(new int[]{0, j});
            }
            if (board[n - 1][j] == 'O') {
                board[n - 1][j] = '#';
                queue.offer(new int[]{n - 1, j});
            }
        }

        // Run BFS to mark all safe 'O's connected to borders
        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int r = curr[0];
            int c = curr[1];

            for (int i = 0; i < 4; i++) {
                int nr = r + dr[i];
                int nc = c + dc[i];

                if (nr >= 0 && nr < n && nc >= 0 && nc < m && board[nr][nc] == 'O') {
                    board[nr][nc] = '#';
                    queue.offer(new int[]{nr, nc});
                }
            }
        }

        // Flip surrounded 'O' -> 'X' and restore safe '#' -> 'O'
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (board[i][j] == '#') {
                    board[i][j] = 'O';
                } else if (board[i][j] == 'O') {
                    board[i][j] = 'X';
                }
            }
        }
    }
}

// --------------------------------------------------
// Approach 2 : Boundary DFS (Optimal)
// --------------------------------------------------
class Optimal {

    int[] dr = {0, 1, 0, -1};
    int[] dc = {1, 0, -1, 0};

    private void dfs(int r, int c, char[][] board) {

        board[r][c] = '#';

        for (int i = 0; i < 4; i++) {
            int nr = r + dr[i];
            int nc = c + dc[i];

            if (nr >= 0 && nr < board.length && nc >= 0 && nc < board[0].length && board[nr][nc] == 'O') {
                dfs(nr, nc, board);
            }
        }
    }

    public void solve(char[][] board) {

        if (board == null || board.length == 0) return;

        int n = board.length;
        int m = board[0].length;

        // Traverse first and last columns
        for (int i = 0; i < n; i++) {
            if (board[i][0] == 'O') {
                dfs(i, 0, board);
            }
            if (board[i][m - 1] == 'O') {
                dfs(i, m - 1, board);
            }
        }

        // Traverse first and last rows
        for (int j = 0; j < m; j++) {
            if (board[0][j] == 'O') {
                dfs(0, j, board);
            }
            if (board[n - 1][j] == 'O') {
                dfs(n - 1, j, board);
            }
        }

        // Flip surrounded 'O' -> 'X' and restore safe '#' -> 'O'
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (board[i][j] == '#') {
                    board[i][j] = 'O';
                } else if (board[i][j] == 'O') {
                    board[i][j] = 'X';
                }
            }
        }
    }
}

// --------------------------------------------------
// Driver Class
// --------------------------------------------------
public class Main {

    private static char[][] copyBoard(char[][] original) {
        char[][] copy = new char[original.length][original[0].length];
        for (int i = 0; i < original.length; i++) {
            copy[i] = Arrays.copyOf(original[i], original[i].length);
        }
        return copy;
    }

    private static void printBoard(char[][] board) {
        for (char[] row : board) {
            System.out.println(Arrays.toString(row));
        }
    }

    public static void main(String[] args) {

        char[][] initialBoard = {
            {'X', 'X', 'X', 'X'},
            {'X', 'O', 'O', 'X'},
            {'X', 'X', 'O', 'X'},
            {'X', 'O', 'X', 'X'}
        };

        char[][] board1 = copyBoard(initialBoard);
        char[][] board2 = copyBoard(initialBoard);

        BoundaryBFS bfs = new BoundaryBFS();
        bfs.solve(board1);
        System.out.println("Boundary BFS Result:");
        printBoard(board1);

        Optimal opt = new Optimal();
        opt.solve(board2);
        System.out.println("\nOptimal DFS Result:");
        printBoard(board2);
    }
}
