package hu.pylos.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GameTest {
    private Game game;
    private Board board;
    private Player white;
    private Player black;

    @BeforeEach
    void setUp() {
        this.game = new Game();
        this.board = this.game.board();
        this.white = this.game.getWhitePlayer();
        this.black = this.game.getBlackPlayer();
    }

    @Test
    void setPlacesBallDecreasesReserveAndSwitchesPlayer() {
        Position target = this.board.getPositionAt(0, 0, 0);

        Assertions.assertTrue(this.game.set(target));
        Assertions.assertEquals(this.white, target.getPlayer());
        Assertions.assertEquals(14, this.white.getReserve());
        Assertions.assertEquals(this.black, this.game.currentPlayer());
    }

    @Test
    void setRejectsOccupiedOrUnsupportedPosition() {
        Position bottom = this.board.getPositionAt(0, 0, 0);
        Position upper = this.board.getPositionAt(1, 0, 0);

        Assertions.assertTrue(this.game.set(bottom));
        Assertions.assertFalse(this.game.set(bottom));
        Assertions.assertFalse(this.game.set(upper));
    }

    @Test
    void raiseMovesOwnBallUpWithoutChangingReserve() {
        this.game.set(this.board.getPositionAt(0, 0, 0));
        this.game.set(this.board.getPositionAt(0, 0, 1));
        this.game.set(this.board.getPositionAt(0, 1, 0));
        this.game.set(this.board.getPositionAt(0, 1, 1));
        this.game.set(this.board.getPositionAt(0, 3, 3));
        this.game.set(this.board.getPositionAt(0, 3, 2));

        int reserveBefore = this.white.getReserve();
        Position source = this.board.getPositionAt(0, 3, 3);
        Position target = this.board.getPositionAt(1, 0, 0);

        Assertions.assertTrue(this.game.raise(source, target));
        Assertions.assertTrue(source.isEmpty());
        Assertions.assertEquals(this.white, target.getPlayer());
        Assertions.assertEquals(reserveBefore, this.white.getReserve());
    }

    @Test
    void formingSquareAllowsRemoveAndFinishRemoveEndsPhase() {
        this.game.set(this.board.getPositionAt(0, 0, 0));
        this.game.set(this.board.getPositionAt(0, 3, 0));
        this.game.set(this.board.getPositionAt(0, 0, 1));
        this.game.set(this.board.getPositionAt(0, 3, 1));
        this.game.set(this.board.getPositionAt(0, 1, 0));
        this.game.set(this.board.getPositionAt(0, 3, 2));
        this.game.set(this.board.getPositionAt(0, 1, 1));

        Assertions.assertEquals(2, this.game.removalsLeft());
        Assertions.assertEquals(this.white, this.game.currentPlayer());

        int reserveBefore = this.white.getReserve();
        Assertions.assertTrue(this.game.remove(this.board.getPositionAt(0, 0, 0)));
        Assertions.assertEquals(reserveBefore + 1, this.white.getReserve());
        Assertions.assertEquals(1, this.game.removalsLeft());

        this.game.finishRemove();
        Assertions.assertEquals(0, this.game.removalsLeft());
        Assertions.assertEquals(this.black, this.game.currentPlayer());
    }

    @Test
    void undoRevertsLastMoveAndRestoresState() {
        Position pos = this.board.getPositionAt(0, 0, 0);
        this.game.set(pos);

        Assertions.assertTrue(this.game.undo());
        Assertions.assertTrue(pos.isEmpty());
        Assertions.assertEquals(15, this.white.getReserve());
        Assertions.assertEquals(this.white, this.game.currentPlayer());
    }

    @Test
    void newGameResetsBoardPlayersAndReserves() {
        this.game.set(this.board.getPositionAt(0, 0, 0));

        this.white.setName("Anna");
        this.white.setBot(false);
        this.black.setName("Bot");
        this.black.setBot(true);
        this.game.newGame();

        Assertions.assertTrue(this.board.isEmpty());
        Assertions.assertEquals("Anna", this.white.getName());
        Assertions.assertEquals("Bot", this.black.getName());
        Assertions.assertTrue(this.black.isBot());
        Assertions.assertEquals(15, this.white.getReserve());
        Assertions.assertEquals(15, this.black.getReserve());
        Assertions.assertEquals(this.white, this.game.currentPlayer());
        Assertions.assertFalse(this.game.canUndo());
    }
}