/*
Problem: Game of Life

According to Wikipedia's article: "The Game of Life, also known simply as Life,
is a cellular automaton devised by the British mathematician John Horton Conway in 1970."

The board is made up of an m x n grid of cells, where each cell has an initial state:
- Live (represented by a 1)
- Dead (represented by a 0)

Each cell interacts with its eight neighbors (horizontal, vertical, diagonal) using the following four rules:
1. Any live cell with fewer than two live neighbors dies as if caused by under-population.
2. Any live cell with two or three live neighbors lives on to the next generation.
3. Any live cell with more than three live neighbors dies, as if by over-population.
4. Any dead cell with exactly three live neighbors becomes a live cell, as if by reproduction.

The next state is created by applying the above rules simultaneously to every cell in the current state,
where births and deaths occur simultaneously. Given the current state of the m x n grid board, update it in-place.

Source: LeetCode Problem #289
https://leetcode.com

Approaches:

1. Brute Force (Extra Copy Matrix)
   - Idea:
     - Create an auxiliary m x n copy of the original board to preserve initial cell states.
     - Count live neighbors for each cell using the untouched copy grid.
     - Apply the four survival/reproduction rules directly onto the original board.

   - Time Complexity: O(m * n)
   - Space Complexity: O(m * n)

2. Better (Bit Manipulation In-Place)
   - Idea:
     - Use the 2nd bit of each integer to store the next state while keeping the 1st bit as the current state.
     - Extract the current state using (board[r][c] & 1).
     - Set the next state using (board[r][c] |= 2) if the cell will be alive.
     - Right-shift every cell by 1 bit (board[r][c] >>= 1) in the final pass.

   - Time Complexity: O(m * n)
   - Space Complexity: O(1) auxiliary space

3. Optimized (In-Place State Encoding)
   - Idea:
     - Encode transitions directly into the grid using temporary states:
       - 0: Dead -> Dead
       - 1: Live -> Live
       - 2: Live -> Dead (was alive)
       - 3: Dead -> Live (was dead)
     - Count neighbors that are either 1 or 2 to preserve original live counts.
     - Finalize the grid in a second pass using board[r][c] %= 2.

   - Time Complexity: O(m * n)
   - Space Complexity: O(1) auxiliary space

   - Most Interview Preferred ✅
*/

import java.util.*;

// Approach 1: Brute Force
class GameOfLifeBrute {

    public void gameOfLife(int[][] board) {

        int rows = board.length;
        int cols = board[0].length;
        int[][] copy = new int[rows][cols];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                copy[r][c] = board[r][c];
            }
        }

        int[] dirs = {-1, 0, 1};

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {

                int liveNeighbors = 0;

                for (int dr : dirs) {
                    for (int dc : dirs) {
                        if (dr == 0 && dc == 0) {
                            continue;
                        }
                        int nr = r + dr;
                        int nc = c + dc;

                        if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && copy[nr][nc] == 1) {
                            liveNeighbors++;
                        }
                    }
                }

                if (copy[r][c] == 1 && (liveNeighbors < 2 || liveNeighbors > 3)) {
                    board[r][c] = 0;
                }
                if (copy[r][c] == 0 && liveNeighbors == 3) {
                    board[r][c] = 1;
                }
            }
        }
    }
}

// Approach 2: Better (Bit Manipulation)
class GameOfLifeBetter {

    public void gameOfLife(int[][] board) {

        int rows = board.length;
        int cols = board[0].length;
        int[] dirs = {-1, 0, 1};

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {

                int liveNeighbors = 0;

                for (int dr : dirs) {
                    for (int dc : dirs) {
                        if (dr == 0 && dc == 0) {
                            continue;
                        }
                        int nr = r + dr;
                        int nc = c + dc;

                        if (nr >= 0 && nr < rows && nc >= 0 && nc < cols) {
                            liveNeighbors += (board[nr][nc] & 1);
                        }
                    }
                }

                if ((board[r][c] & 1) == 1 && (liveNeighbors == 2 || liveNeighbors == 3)) {
                    board[r][c] |= 2;
                }
                if ((board[r][c] & 1) == 0 && liveNeighbors == 3) {
                    board[r][c] |= 2;
                }
            }
        }

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                board[r][c] >>= 1;
            }
        }
    }
}

// Approach 3: Optimized (In-Place State Encoding)
class GameOfLifeOptimized {

    public void gameOfLife(int[][] board) {

        int rows = board.length;
        int cols = board[0].length;
        int[] dirs = {-1, 0, 1};

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {

                int liveNeighbors = 0;

                for (int dr : dirs) {
                    for (int dc : dirs) {
                        if (dr == 0 && dc == 0) {
                            continue;
                        }
                        int nr = r + dr;
                        int nc = c + dc;

                        if (nr >= 0 && nr < rows && nc >= 0 && nc < cols) {
                            if (board[nr][nc] == 1 || board[nr][nc] == 2) {
                                liveNeighbors++;
                            }
                        }
                    }
                }

                if (board[r][c] == 1 && (liveNeighbors < 2 || liveNeighbors > 3)) {
                    board[r][c] = 2;
                }
                if (board[r][c] == 0 && liveNeighbors == 3) {
                    board[r][c] = 3;
                }
            }
        }

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                board[r][c] %= 2;
            }
        }
    }
}

// Driver Class
public class Main {

    public static void main(String[] args) {

        int[][] board1 = {
            {0, 1, 0},
            {0, 0, 1},
            {1, 1, 1},
            {0, 0, 0}
        };
        GameOfLifeBrute brute = new GameOfLifeBrute();
        brute.gameOfLife(board1);
        System.out.println("Brute Force Output: " + Arrays.deepToString(board1)); // [[0, 0, 0], [1, 0, 1], [0, 1, 1], [0, 1, 0]]

        int[][] board2 = {
            {0, 1, 0},
            {0, 0, 1},
            {1, 1, 1},
            {0, 0, 0}
        };
        GameOfLifeBetter better = new GameOfLifeBetter();
        better.gameOfLife(board2);
        System.out.println("Better Output: " + Arrays.deepToString(board2)); // [[0, 0, 0], [1, 0, 1], [0, 1, 1], [0, 1, 0]]

        int[][] board3 = {
            {0, 1, 0},
            {0, 0, 1},
            {1, 1, 1},
            {0, 0, 0}
        };
        GameOfLifeOptimized optimized = new GameOfLifeOptimized();
        optimized.gameOfLife(board3);
        System.out.println("Optimized Output: " + Arrays.deepToString(board3)); // [[0, 0, 0], [1, 0, 1], [0, 1, 1], [0, 1, 0]]
    }
}
