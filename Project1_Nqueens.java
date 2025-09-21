/*
Punyabhorn Komenratanakul 6613121
Ruaengsiri Nantavit       6613122
Pawanvaree Gonsup         6613255
*/

package Project1_6613122;

import java.util.*;

public class Project1_Nqueens {
    private int size;
    private char[][] board;
    private Scanner scanner;

    public Project1_Nqueens(int n) {
        this.size = n;
        this.board = new char[n][n];
        this.scanner = new Scanner(System.in);

        // Initialize the board with empty spaces
        for (char[] row : board) {
            Arrays.fill(row, '.');
        }
    }

    public void printBoard() {
        System.out.print("    ");
        for (int i = 0; i < size; i++) {
            System.out.print((i+1) + " ");
        }
        System.out.println();

        for (int i = 0; i < size; i++) {
            System.out.print((i+1) + " | ");
            for (int j = 0; j < size; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    private boolean isSafe(int row, int col) {
        // Check row for another Queen
        for (int i = 0; i < col; i++) {
            if (board[row][i] == 'Q') {
                return false;
            }
        }

        // Check upper diagonal for another Queen
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }

        // Check lower diagonal for another Queen
        for (int i = row + 1, j = col - 1; i < size && j >= 0; i++, j--) {
            if (board[i][j] == 'Q') {
                return false;
            }
        }

        return true;
    }

    public boolean solve(int col) {
        if (col >= size) {
            return true; // All queens are placed
        }
	
	for (int i = 0; i < size; i++) {
            if (board[i][col] == 'Q') {
                if(isSafe(i, col)){
                    return solve(col + 1); // Move to next column
                }
                else{
                    return false;
                }
            }   
        }

        for (int i = 0; i < size; i++) {
            if (isSafe(i, col)) {
                board[i][col] = 'Q'; // Place queen
                if (solve(col + 1)) {
                    return true;
                }
                board[i][col] = '.'; // Backtrack
            }
        }
        return false;
    }

    public void placeFirstQueen() {
        int row = -1, col = -1;
        while (true) {
            try {
                System.out.println("Enter row (1 to " + size + ")");
                row = scanner.nextInt()-1;
                System.out.println("Enter column (1 to " + size + ")");
                col = scanner.nextInt()-1;

                if (row >= 0 && row < size && col >= 0 && col < size) {
                    board[row][col] = 'Q';
                    break;
                } else {
                    System.out.println("Invalid position. Try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter an integer.");
                scanner.next(); // Clear buffer
            }
        }
    }

    public void startPrograme() {
        //printBoard();
        //System.out.println("========================================================");
        
        System.out.println("Manually place the First Queen? (y for yes, others for no)");
        String choice = scanner.next().toLowerCase();

        if (choice.equals("y")) {
            placeFirstQueen();
        }
        
        System.out.println("Initial Board:");
        printBoard();
        System.out.println("========================================================");

        if (solve(0)) {
            System.out.println("Solution:");
            printBoard();
        } else {
            System.out.println("No solution exists.");
        }
        
        System.out.println("========================================================");
    }

    public static int getValidIntegerInput(String message, int min) {
        Scanner scanner = new Scanner(System.in);
        int input;
        while (true) {
            try {
                System.out.println(message);
                input = scanner.nextInt();
                if (input >= min) {
                    return input;
                } else {
                    System.out.println("Input must be at least " + min + ". Try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter an integer.");
                scanner.next(); // Clear invalid input
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) { // Loop to allow running multiple times
            int n = getValidIntegerInput("Enter N for the N*N board (N must be at least 4):", 4);
            Project1_Nqueens nqueens = new Project1_Nqueens(n);
            nqueens.startPrograme();

            System.out.println("Try new board? (y for yes, others for no)");
            String again = scanner.next().toLowerCase();
            if (!again.equals("y")) {
                System.out.println("Program ended. Goodbye!");
                break; // Exit the loop
            }
            System.out.println("========================================================");
        }
        scanner.close(); // Close the scanner when exiting
    }
}