import java.util.Scanner;

public class p4
 {

    static int N;

    // Function to print board
    static void printBoard(int board[][]) {

        System.out.println();

        for (int i = 0; i < N; i++) {

            for (int j = 0; j < N; j++) {
                if(board[i][j]==1)
                    System.out.print("Q ");
                else
                    System.out.print(". ");

                
            }

            System.out.println();
        }
    }

    // Check safe position
    static boolean isSafe(int board[][], int row, int col) {

        int i, j;

        // Check left row
        for (i = 0; i < col; i++) {
            if (board[row][i] == 1)
                return false;
        }

        // Check upper diagonal
        for (i = row, j = col; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 1)
                return false;
        }

        // Check lower diagonal
        for (i = row, j = col; i < N && j >= 0; i++, j--) {
            if (board[i][j] == 1)
                return false;
        }

        return true;
    }

    // Main backtracking function
    static void solve(int board[][], int col) {

        // All queens placed
        if (col == N) {
            printBoard(board);
            return;
        }

        // Try each row
        for (int i = 0; i < N; i++) {

            if (isSafe(board, i, col)) {

                // Place queen
                board[i][col] = 1;

                // Recur for next column
                solve(board, col + 1);

                // Remove queen (Backtrack)
                board[i][col] = 0;
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of N:n must be greater than 3: ");
        N = sc.nextInt();

        int board[][] = new int[N][N];

        solve(board, 0);

        sc.close();
    }
}