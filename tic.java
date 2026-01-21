import java.util.Scanner;

public class TicTacToe {

    static char[][] board = new char[3][3];
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("      TIC TAC TOE GAME");
        System.out.println("=================================");
        System.out.println("Instructions:");
        System.out.println("- This is a 2 player game (X and O)");
        System.out.println("- Enter row and column between 0 and 2");
        System.out.println("- Example input: 1 2");
        System.out.println();

        boolean playAgain;

        do {
            initializeBoard();
            playGame();

            System.out.print("Do you want to play again? (y/n): ");
            char choice = sc.next().charAt(0);
            playAgain = (choice == 'y' || choice == 'Y');

        } while (playAgain);

        System.out.println("Thanks for playing!");
    }

    // Initialize board with empty cells
    static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    // Main game loop
    static void playGame() {
        char currentPlayer = 'X';
        boolean gameOver = false;
        int moves = 0;

        while (!gameOver) {

            printBoard();
            System.out.println("Player " + currentPlayer + "'s turn");

            int row, col;

            while (true) {
                System.out.print("Enter row and column: ");

                if (!sc.hasNextInt()) {
                    System.out.println("Invalid input! Enter numbers only.");
                    sc.next();
                    continue;
                }

                row = sc.nextInt();
                col = sc.nextInt();

                if (isValidMove(row, col)) {
                    break;
                } else {
                    System.out.println("Invalid move! Try again.");
                }
            }

            board[row][col] = currentPlayer;
            moves++;

            if (checkWinner(currentPlayer)) {
                printBoard();
                System.out.println("🎉 Player " + currentPlayer + " wins!");
                gameOver = true;
            } else if (moves == 9) {
                printBoard();
                System.out.println("🤝 It's a draw!");
                gameOver = true;
            } else {
                // Switch player
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
        }
    }

    // Print the board
    static void printBoard() {
        System.out.println();
        System.out.println("  0 1 2");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j]);
                if (j < 2) System.out.print("|");
            }
            System.out.println();
            if (i < 2) System.out.println("  -----");
        }
        System.out.println();
    }

    // Check if move is valid
    static boolean isValidMove(int row, int col) {
        return row >= 0 && row < 3 &&
               col >= 0 && col < 3 &&
               board[row][col] == ' ';
    }

    // Check winner
    static boolean checkWinner(char player) {

        // Rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player &&
                board[i][1] == player &&
                board[i][2] == player)
                return true;
        }

        // Columns
        for (int j = 0; j < 3; j++) {
            if (board[0][j] == player &&
                board[1][j] == player &&
                board[2][j] == player)
                return true;
        }

        // Diagonals
        if (board[0][0] == player &&
            board[1][1] == player &&
            board[2][2] == player)
            return true;

        if (board[0][2] == player &&
            board[1][1] == player &&
            board[2][0] == player)
            return true;

        return false;
    }
}
