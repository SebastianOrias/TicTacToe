/**
 * TicTacToe Game - Frontend Implementation
 * A 3x3 board game where two players (X and O) take turns placing pieces
 */
public class TicTacToe {
    private static final int BOARD_SIZE = 3;
    private static final char EMPTY = ' ';
    private static final char PLAYER_X = 'X';
    private static final char PLAYER_O = 'O';
    
    private char[][] board;
    private char currentPlayer;
    private int moveCount;
    
    /**
     * Initializes a new TicTacToe game with an empty board
     * First player is always X
     */
    public TicTacToe() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        this.currentPlayer = PLAYER_X;
        this.moveCount = 0;
        
        // Initialize board with empty spaces
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = EMPTY;
            }
        }
    }
    
    /**
     * Places a piece on the board at the specified position
     * 
     * @param x X-coordinate (0-2)
     * @param y Y-coordinate (0-2)
     * @param player Player piece ('X' or 'O')
     * @throws IllegalArgumentException if x is out of bounds
     * @throws IllegalArgumentException if y is out of bounds
     * @throws IllegalArgumentException if position is already occupied
     */
    public void placePiece(int x, int y, char player) {
        // Validate X axis
        if (x < 0 || x >= BOARD_SIZE) {
            throw new IllegalArgumentException("X coordinate out of bounds: " + x);
        }
        
        // Validate Y axis
        if (y < 0 || y >= BOARD_SIZE) {
            throw new IllegalArgumentException("Y coordinate out of bounds: " + y);
        }
        
        // Validate position is empty
        if (board[x][y] != EMPTY) {
            throw new IllegalArgumentException("Position already occupied: (" + x + ", " + y + ")");
        }
        
        board[x][y] = player;
        moveCount++;
    }
    
    /**
     * Gets the current player (the one who should play next)
     * First move is always X
     * Turns alternate between X and O
     * 
     * @return 'X' or 'O' representing the current player
     */
    public char getCurrentPlayer() {
        return currentPlayer;
    }
    
    /**
     * Switches to the next player
     * If current player is X, next is O
     * If current player is O, next is X
     */
    public void switchPlayer() {
        if (currentPlayer == PLAYER_X) {
            currentPlayer = PLAYER_O;
        } else {
            currentPlayer = PLAYER_X;
        }
    }
    
    /**
     * Checks if there is a winner on the board
     * A player wins by connecting a complete line (horizontal, vertical, or diagonal)
     * 
     * @return 'X' if X wins, 'O' if O wins, ' ' (space) if no winner
     */
    public char checkWinner() {
        // Check horizontal lines
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (board[i][0] != EMPTY && 
                board[i][0] == board[i][1] && 
                board[i][1] == board[i][2]) {
                return board[i][0];
            }
        }
        
        // Check vertical lines
        for (int j = 0; j < BOARD_SIZE; j++) {
            if (board[0][j] != EMPTY && 
                board[0][j] == board[1][j] && 
                board[1][j] == board[2][j]) {
                return board[0][j];
            }
        }
        
        // Check diagonal (top-left to bottom-right)
        if (board[0][0] != EMPTY && 
            board[0][0] == board[1][1] && 
            board[1][1] == board[2][2]) {
            return board[0][0];
        }
        
        // Check diagonal (top-right to bottom-left)
        if (board[0][2] != EMPTY && 
            board[0][2] == board[1][1] && 
            board[1][1] == board[2][0]) {
            return board[0][2];
        }
        
        // No winner
        return EMPTY;
    }
    
    /**
     * Gets the current board state
     * 
     * @return 2D array representing the board
     */
    public char[][] getBoard() {
        return board;
    }
    
    /**
     * Gets the number of moves made so far
     * 
     * @return number of moves
     */
    public int getMoveCount() {
        return moveCount;
    }
    
    /**
     * Checks if the board is full
     * 
     * @return true if all positions are occupied, false otherwise
     */
    public boolean isBoardFull() {
        return moveCount == BOARD_SIZE * BOARD_SIZE;
    }
    
    /**
     * Returns a string representation of the board
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                sb.append(board[i][j]);
                if (j < BOARD_SIZE - 1) sb.append(" | ");
            }
            if (i < BOARD_SIZE - 1) sb.append("\n---------\n");
        }
        return sb.toString();
    }
}
