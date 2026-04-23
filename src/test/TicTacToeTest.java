import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class TicTacToeTest {
    
    private TicTacToe game;
    
    @BeforeEach
    public void setUp() {
        game = new TicTacToe();
    }
    
    // ============ REQUERIMIENTO 1: Piece Placement Tests ============
    
    /**
     * Requirement 1 - Test 1: Throw exception when piece is outside X axis
     */
    @Test
    public void testPlacePieceOutOfBoundsNegativeX() {
        assertThrows(IllegalArgumentException.class, () -> {
            game.placePiece(-1, 0, 'X');
        });
    }
    
    @Test
    public void testPlacePieceOutOfBoundsPositiveX() {
        assertThrows(IllegalArgumentException.class, () -> {
            game.placePiece(3, 0, 'X');
        });
    }
    
    /**
     * Requirement 1 - Test 2: Throw exception when piece is outside Y axis
     */
    @Test
    public void testPlacePieceOutOfBoundsNegativeY() {
        assertThrows(IllegalArgumentException.class, () -> {
            game.placePiece(0, -1, 'X');
        });
    }
    
    @Test
    public void testPlacePieceOutOfBoundsPositiveY() {
        assertThrows(IllegalArgumentException.class, () -> {
            game.placePiece(0, 3, 'X');
        });
    }
    
    /**
     * Requirement 1 - Test 3: Throw exception when position is already occupied
     */
    @Test
    public void testPlacePieceAlreadyOccupied() {
        game.placePiece(0, 0, 'X');
        assertThrows(IllegalArgumentException.class, () -> {
            game.placePiece(0, 0, 'O');
        });
    }
    
    @Test
    public void testPlacePieceAlreadyOccupiedMultipleTimes() {
        game.placePiece(1, 1, 'X');
        assertThrows(IllegalArgumentException.class, () -> {
            game.placePiece(1, 1, 'X');
        });
        assertThrows(IllegalArgumentException.class, () -> {
            game.placePiece(1, 1, 'O');
        });
    }
    
    @Test
    public void testValidPiecePlacement() {
        // Should not throw exception
        assertDoesNotThrow(() -> {
            game.placePiece(0, 0, 'X');
            game.placePiece(1, 1, 'O');
            game.placePiece(2, 2, 'X');
        });
    }
    
    // ============ REQUERIMIENTO 2: Player Turn Tests ============
    
    /**
     * Requirement 2 - Test 1: First player is always 'X'
     */
    @Test
    public void testFirstPlayerIsAlwaysX() {
        assertEquals('X', game.getCurrentPlayer());
    }
    
    /**
     * Requirement 2 - Test 2: If last turn was played by 'X', next turn is 'O'
     */
    @Test
    public void testNextPlayerAfterXIsO() {
        assertEquals('X', game.getCurrentPlayer());
        game.switchPlayer();
        assertEquals('O', game.getCurrentPlayer());
    }
    
    /**
     * Requirement 2 - Test 3: If last turn was played by 'O', next turn is 'X'
     */
    @Test
    public void testNextPlayerAfterOIsX() {
        game.switchPlayer(); // Now O's turn
        assertEquals('O', game.getCurrentPlayer());
        game.switchPlayer(); // Now X's turn
        assertEquals('X', game.getCurrentPlayer());
    }
    
    @Test
    public void testPlayerAlternation() {
        // Start with X
        assertEquals('X', game.getCurrentPlayer());
        
        // Switch to O
        game.switchPlayer();
        assertEquals('O', game.getCurrentPlayer());
        
        // Switch back to X
        game.switchPlayer();
        assertEquals('X', game.getCurrentPlayer());
        
        // Switch to O
        game.switchPlayer();
        assertEquals('O', game.getCurrentPlayer());
    }
    
    // ============ REQUERIMIENTO 3: Win Condition Tests ============
    
    /**
     * Requirement 3 - Test 1: No winner if win condition is not met
     */
    @Test
    public void testNoWinnerOnEmptyBoard() {
        assertEquals(' ', game.checkWinner());
    }
    
    @Test
    public void testNoWinnerWithScatteredPieces() {
        game.placePiece(0, 0, 'X');
        game.placePiece(1, 1, 'O');
        game.placePiece(2, 2, 'X');
        game.placePiece(0, 1, 'O');
        assertEquals(' ', game.checkWinner());
    }
    
    @Test
    public void testNoWinnerWithIncompleteLines() {
        // Incomplete horizontal line
        game.placePiece(0, 0, 'X');
        game.placePiece(0, 1, 'X');
        assertEquals(' ', game.checkWinner());
    }
    
    /**
     * Requirement 3 - Test 2: Player wins when entire horizontal line is occupied
     */
    @Test
    public void testWinnerHorizontalTopRow() {
        game.placePiece(0, 0, 'X');
        game.placePiece(0, 1, 'X');
        game.placePiece(0, 2, 'X');
        assertEquals('X', game.checkWinner());
    }
    
    @Test
    public void testWinnerHorizontalMiddleRow() {
        game.placePiece(1, 0, 'O');
        game.placePiece(1, 1, 'O');
        game.placePiece(1, 2, 'O');
        assertEquals('O', game.checkWinner());
    }
    
    @Test
    public void testWinnerHorizontalBottomRow() {
        game.placePiece(2, 0, 'X');
        game.placePiece(2, 1, 'X');
        game.placePiece(2, 2, 'X');
        assertEquals('X', game.checkWinner());
    }
    
    /**
     * Requirement 3 - Test 3: Player wins when entire vertical line is occupied
     */
    @Test
    public void testWinnerVerticalLeftColumn() {
        game.placePiece(0, 0, 'X');
        game.placePiece(1, 0, 'X');
        game.placePiece(2, 0, 'X');
        assertEquals('X', game.checkWinner());
    }
    
    @Test
    public void testWinnerVerticalMiddleColumn() {
        game.placePiece(0, 1, 'O');
        game.placePiece(1, 1, 'O');
        game.placePiece(2, 1, 'O');
        assertEquals('O', game.checkWinner());
    }
    
    @Test
    public void testWinnerVerticalRightColumn() {
        game.placePiece(0, 2, 'X');
        game.placePiece(1, 2, 'X');
        game.placePiece(2, 2, 'X');
        assertEquals('X', game.checkWinner());
    }
    
    /**
     * Requirement 3 - Test 4: Player wins when entire diagonal line is occupied
     */
    @Test
    public void testWinnerDiagonalTopLeftToBottomRight() {
        game.placePiece(0, 0, 'X');
        game.placePiece(1, 1, 'X');
        game.placePiece(2, 2, 'X');
        assertEquals('X', game.checkWinner());
    }
    
    @Test
    public void testWinnerDiagonalTopRightToBottomLeft() {
        game.placePiece(0, 2, 'O');
        game.placePiece(1, 1, 'O');
        game.placePiece(2, 0, 'O');
        assertEquals('O', game.checkWinner());
    }
    
    @Test
    public void testNoWinnerWithMixedDiagonal() {
        game.placePiece(0, 0, 'X');
        game.placePiece(1, 1, 'X');
        game.placePiece(2, 2, 'O');
        assertEquals(' ', game.checkWinner());
    }
    
    /**
     * Additional comprehensive tests
     */
    @Test
    public void testGameSimulation() {
        // Simulate a complete game where X wins with middle row
        game.placePiece(0, 0, 'X');
        game.switchPlayer();
        
        game.placePiece(0, 1, 'O');
        game.switchPlayer();
        
        game.placePiece(1, 0, 'X');
        game.switchPlayer();
        
        game.placePiece(1, 1, 'O');
        game.switchPlayer();
        
        game.placePiece(1, 2, 'X');
        game.switchPlayer();
        
        game.placePiece(2, 0, 'O');
        game.switchPlayer();
        
        game.placePiece(1, 1, 'X'); // This should fail - position occupied
        assertThrows(IllegalArgumentException.class, () -> {
            game.placePiece(1, 1, 'X');
        });
    }
    
    @Test
    public void testBoardState() {
        game.placePiece(0, 0, 'X');
        game.placePiece(1, 1, 'O');
        game.placePiece(2, 2, 'X');
        
        char[][] board = game.getBoard();
        assertEquals('X', board[0][0]);
        assertEquals('O', board[1][1]);
        assertEquals('X', board[2][2]);
        assertEquals(' ', board[0][1]);
    }
    
    @Test
    public void testMoveCount() {
        assertEquals(0, game.getMoveCount());
        game.placePiece(0, 0, 'X');
        assertEquals(1, game.getMoveCount());
        game.placePiece(1, 1, 'O');
        assertEquals(2, game.getMoveCount());
    }
    
    @Test
    public void testIsBoardFull() {
        assertFalse(game.isBoardFull());
        
        // Fill the board
        game.placePiece(0, 0, 'X');
        game.placePiece(0, 1, 'O');
        game.placePiece(0, 2, 'X');
        game.placePiece(1, 0, 'O');
        game.placePiece(1, 1, 'X');
        game.placePiece(1, 2, 'O');
        game.placePiece(2, 0, 'X');
        game.placePiece(2, 1, 'O');
        game.placePiece(2, 2, 'X');
        
        assertTrue(game.isBoardFull());
    }
}
