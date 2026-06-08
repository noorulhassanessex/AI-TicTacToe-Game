import java.util.*;


//represents the 5x5 tic tac board
// Each cell stores one of three values:
//  0 = empty
//  1 = X (AI player)
//  2 = O (human player)
//
//  The class provides methods for checking valid moves,
//  placing and undoing moves, detecting wins, listing
//  available positions, and displaying the board.
class Board {
    //assignments requirement 5x5 board
    public final int size = 5;

    // internal grid
    private final int[][] board = new int[size][size];

    // Input scanner (used by main as b.scan)
    Scanner scan = new Scanner(System.in);

    // Game ends if X wins, O wins, or no moves remain (draw)
    public boolean isGameOver() {
        return hasXWon() || hasOWon() || getAvailablePoints().isEmpty();
    }

    // A move is valid if it is inside the board and the cell is empty.
    public boolean isValidMove(Point p) {
        if (p == null) return false;
        if (p.x < 0 || p.x >= size || p.y < 0 || p.y >= size) return false;
        return board[p.x][p.y] == 0;
    }

    // Get the state of a cell at a Point
    public int getState(Point point) {
        return board[point.x][point.y];
    }

    // Place a move (player 1 or 2), or undo (player 0)
    public void placeAMove(Point point, int player) {
        board[point.x][point.y] = player;
    }

    // Collect all empty cells (used by minimax to generate successors)
    public List<Point> getAvailablePoints() {
        List<Point> availablePoints = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] == 0) {
                    availablePoints.add(new Point(i, j));
                }
            }
        }
        return availablePoints;
    }

    // Helper for heuristic: safe read access to internal grid
    public int getCell(int r, int c) {
        return board[r][c];
    }

    // Check if X (player 1) has 5 in a line
    public boolean hasXWon() {
        return hasPlayerWon(1);
    }

    // Check if O (player 2) has 5 in a line
    public boolean hasOWon() {
        return hasPlayerWon(2);
    }
    // checks 5 in a line in:
    //any row
    //any column
    // either of the two length 5 diagonals
    // on a 5x5 board , a winning line must cover all 5 cells in that row/columns/diagonals

    // rows
    private boolean hasPlayerWon(int player) {
        for (int r = 0; r < size; r++) {
            boolean win = true;
            for (int c = 0; c < size; c++) {
                if (board[r][c] != player) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }

        // columns
        for (int c = 0; c < size; c++) {
            boolean win = true;
            for (int r = 0; r < size; r++) {
                if (board[r][c] != player) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }

        // main diagonal
        boolean mainDiag = true;
        for (int i = 0; i < size; i++) {
            if (board[i][i] != player) {
                mainDiag = false;
                break;
            }
        }
        if (mainDiag) return true;

        // anti diagonal
        boolean antiDiag = true;
        for (int i = 0; i < size; i++) {
            if (board[i][size - 1 - i] != player) {
                antiDiag = false;
                break;
            }
        }
        return antiDiag;
    }


    // Print the board:
    // X for player 1, O for player 2, . for empty.
    public void displayBoard() {
        System.out.println();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] == 1) System.out.print("X ");
                else if (board[i][j] == 2) System.out.print("O ");
                else System.out.print(". ");
            }
            System.out.println();
        }
    }
}



