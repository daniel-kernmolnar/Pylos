package hu.pylos.model;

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
}