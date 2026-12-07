package hu.pylos.model;

import java.awt.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;

public class BoardTest {
    private Board board;

    @BeforeEach
    void setUp() {
        this.board = new Board();
    }

    @Test
    void shouldBeEmptyWhenCreated() {
        Assertions.assertTrue(this.board.isEmpty());
    }

    @Test
    void bottomLevelPositionsAreSupportedWhenBoardIsCreated() {
        int level = 0;

        for (int index = Board.FIRST_INDEX_ON[level]; index <= Board.LAST_INDEX_ON[level]; index++) {
            Assertions.assertTrue(this.board.positions().get(index).isSupported());
        }
    }

    @Test
    void interimAndTopAreNotSupportedWhenBoardIsCreated() {
        int[] levels = {1, 2, 3};

        for (int level : levels) {
            for (int index = Board.FIRST_INDEX_ON[level]; index <= Board.LAST_INDEX_ON[level]; index++) {
                Assertions.assertFalse(this.board.positions().get(index).isSupported());
            }
        }
    }

    @Test
    void getPositionAtReturnsValidPositionAndNullOutOfBounds() {
        Position apex = this.board.getPositionAt(3, 0, 0);

        Assertions.assertNotNull(apex);
        Assertions.assertEquals(3, apex.lvl());

        Assertions.assertNull(this.board.getPositionAt(-1, 0, 0));
        Assertions.assertNull(this.board.getPositionAt(4, 0, 0));
        Assertions.assertNull(this.board.getPositionAt(0, 4, 0));
    }

    @Test
    void isFullReturnsTrueOnlyWhenAllPositionsOccupied() {
        Assertions.assertFalse(this.board.isFull());

        Player white = new Player(Color.WHITE, "Világos", false);
        for (Position pos : this.board.positions()) {
            pos.setPlayer(white);
        }

        Assertions.assertTrue(this.board.isFull());
    }
}