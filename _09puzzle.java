/* 
Q9: The 15-puzzle (also known as the sliding puzzle) consists of a 4×4 grid containing 15
numbered tiles (from 1 to 15) and one empty space. The objective is to rearrange the
tiles by sliding them horizontally or vertically into the empty space to achieve the
correct ascending order, as shown below: [Experiential Learning]

1 2 3 4
5 6 7 8
9 10 11 12
13 14 15 _ 
*/

import java.util.Scanner;
import java.util.Random;

public class _09puzzle{
    private static final int SIZE = 4;
    private static int[][] board = new int[SIZE][SIZE];
    private static int emptyRow, emptyCol;
    // Initialize the board with solved state
    public static void initializeBoard() {
        int num = 1;
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (i == SIZE - 1 && j == SIZE - 1) {
                    board[i][j] = 0; // Empty space
                    emptyRow = i;
                    emptyCol = j;
                } else {
                    board[i][j] = num++;
                }
            }
        }
    }
    
    // Display the board
    public static void displayBoard() {
        System.out.println("\n+----+----+----+----+");
        for (int i = 0; i < SIZE; i++) {
            System.out.print("|");
            for (int j = 0; j < SIZE; j++) {
                if (board[i][j] == 0) {
                    System.out.print("    |");
                } else {
                    System.out.printf(" %2d |", board[i][j]);
                }
            }
            System.out.println("\n+----+----+----+----+");
        }
    }
    
    // Shuffle the board
    public static void shuffleBoard(int moves) {
        Random rand = new Random();
        char[] directions = {'W', 'A', 'S', 'D'};
        
        for (int i = 0; i < moves; i++) {
            char dir = directions[rand.nextInt(4)];
            moveTile(dir, false); // false = don't display during shuffle
        }
    }
    
    // Move tile in the specified direction
    public static boolean moveTile(char direction, boolean display) {
        int newRow = emptyRow;
        int newCol = emptyCol;
        
        switch (Character.toUpperCase(direction)) {
            case 'W': // Move tile down (empty moves up)
                newRow = emptyRow - 1;
                break;
            case 'S': // Move tile up (empty moves down)
                newRow = emptyRow + 1;
                break;
            case 'A': // Move tile right (empty moves left)
                newCol = emptyCol - 1;
                break;
            case 'D': // Move tile left (empty moves right)
                newCol = emptyCol + 1;
                break;
            default:
                if (display) {
                    System.out.println("Invalid move! Use W/A/S/D");
                }
                return false;
        }
        
        // Check if move is valid
        if (newRow >= 0 && newRow < SIZE && newCol >= 0 && newCol < SIZE) {
            // Swap empty space with the tile
            board[emptyRow][emptyCol] = board[newRow][newCol];
            board[newRow][newCol] = 0;
            emptyRow = newRow;
            emptyCol = newCol;
            return true;
        } else {
            if (display) {
                System.out.println("Invalid move! Can't move in that direction.");
            }
            return false;
        }
    }
    
    // Check if puzzle is solved
    public static boolean isSolved() {
        int num = 1;
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (i == SIZE - 1 && j == SIZE - 1) {
                    return board[i][j] == 0;
                }
                if (board[i][j] != num++) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== 15-PUZZLE GAME ===");
        System.out.println("\nGoal: Arrange tiles in ascending order (1-15)");
        System.out.println("Controls: W (Up), S (Down), A (Left), D (Right), Q (Quit)");
        // Initialize and shuffle
        initializeBoard();
        System.out.print("\nEnter number of shuffles (recommended 20-50): ");
        int shuffles = sc.nextInt();
        shuffleBoard(shuffles);
        int moveCount = 0;
        // Game loop
        while (!isSolved()) {
            displayBoard();
            System.out.println("\nMoves: " + moveCount);
            System.out.print("Enter move (W/A/S/D) or Q to quit: ");
            String input = sc.next();
            if (input.equalsIgnoreCase("Q")) {
                System.out.println("Game quit. Thanks for playing!");
                break;
            } 
            if (input.length() > 0) {
                if (moveTile(input.charAt(0), true)) {
                    moveCount++;
                }
            }
        }
        if (isSolved()) {
            displayBoard();
            System.out.println("\n*** CONGRATULATIONS! ***");
            System.out.println("You solved the puzzle in " + moveCount + " moves!");
        }    
        sc.close();
    }
}