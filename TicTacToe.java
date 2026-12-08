package com.consoleapplication;
import java.util.Scanner;
public class TicTacToe {
    static char[][] board = new char[3][3];
    // Console colors
    static final String RESET = "\u001B[0m";
    static final String RED = "\u001B[31m";
    static final String GREEN = "\u001B[32m";
    static final String CYAN = "\u001B[36m";
    static final String YELLOW = "\u001B[33m";
    static final String PURPLE = "\u001B[35m";
    static final String BOLD = "\u001B[1m";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char currentPlayer = 'X';
        boolean gameOver = false;

        // Initialize board
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }

        // Welcome screen
        System.out.println(CYAN + BOLD);
        System.out.println("=================================");
        System.out.println("       TIC TAC TOE GAME");
        System.out.println("=================================");
        System.out.println(RESET);

        System.out.println(YELLOW + " Player X  : First Player");
        System.out.println(" Player O  : Second Player");
        System.out.println(RESET);

        while (!gameOver) {

            printBoard();

            System.out.println(PURPLE + BOLD);
            System.out.println("   PLAYER " + currentPlayer + "'S TURN");
            System.out.println(RESET);

            System.out.print("Enter row (0-2): ");
            int row = sc.nextInt();

            System.out.print("Enter column (0-2): ");
            int col = sc.nextInt();

            // Validate position
            if (row < 0 || row > 2 || col < 0 || col > 2) {
                System.out.println(RED +
                    "Invalid position! Try again." + RESET);
                continue;
            }

            if (board[row][col] != ' ') {
                System.out.println(RED +
                    "Position already occupied! Try again." + RESET);
                continue;
            }

            // Place player's symbol
            board[row][col] = currentPlayer;

            // Check winner
            if (checkWinner(currentPlayer)) {

                printBoard();

                System.out.println(GREEN + BOLD);
                System.out.println("*********************************");
                System.out.println("       PLAYER " + currentPlayer + " WINS!");
                System.out.println("*********************************");
                System.out.println(RESET);

                gameOver = true;
            }

            // Check draw
            else if (isDraw()) {

                printBoard();

                System.out.println(YELLOW + BOLD);
                System.out.println("*********************************");
                System.out.println("         GAME DRAW!");
                System.out.println("*********************************");
                System.out.println(RESET);

                gameOver = true;
            }

            // Switch player
            else {
                currentPlayer =
                    (currentPlayer == 'X') ? 'O' : 'X';
            }
        }

        System.out.println(CYAN + BOLD);
        System.out.println("     THANK YOU FOR PLAYING!");
        System.out.println("=================================");
        System.out.println(RESET);

        sc.close();
    }

    // Display board
    static void printBoard() {

        System.out.println();
        System.out.println(CYAN + "       GAME BOARD" + RESET);
        System.out.println();

        System.out.println("       0   1   2");
        System.out.println("     +---+---+---+");

        for (int i = 0; i < 3; i++) {

            System.out.print("  " + i + "  |");

            for (int j = 0; j < 3; j++) {

                char symbol = board[i][j];

                if (symbol == 'X') {
                    System.out.print(RED + " X " + RESET);
                }
                else if (symbol == 'O') {
                    System.out.print(GREEN + " O " + RESET);
                }
                else {
                    System.out.print("   ");
                }

                System.out.print("|");
            }

            System.out.println();
            System.out.println("     +---+---+---+");
        }

        System.out.println();
    }

    // Check winner
    static boolean checkWinner(char player) {

        // Check rows and columns
        for (int i = 0; i < 3; i++) {

            if (board[i][0] == player &&
                board[i][1] == player &&
                board[i][2] == player) {
                return true;
            }

            if (board[0][i] == player &&
                board[1][i] == player &&
                board[2][i] == player) {
                return true;
            }
        }
        // Check diagonals
        if (board[0][0] == player &&
            board[1][1] == player &&
            board[2][2] == player) {
            return true;
        }

        if (board[0][2] == player &&
            board[1][1] == player &&
            board[2][0] == player) {
            return true;
        }

        return false;
    }
    // Check draw
    static boolean isDraw() {

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}
