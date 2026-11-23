package hu.pylos.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class BoardTest {
    private Board board;

    @BeforeEach
    public void setUp() {
        this.board = new Board();
    }

    @Test
    public void shouldBeEmptyWhenCreated() {
        Assertions.assertTrue(this.board.isEmpty());
    }

    @Test
    public void bottomLevelPositionsAreSupportedWhenBoardIsCreated() {
        int level = 0;

        for (int index = Board.FIRST_INDEX_ON[level]; index <= 15; index++) {
            Assertions.assertTrue(this.board.getPositions().get(index).isSupported());
        }
    }

    @Test
    public void interimAndTopAreNotSupportedWhenBoardIsCreated() {
        int[] levels = {1, 2, 3};

        for (int level : levels) {
            for (int index = Board.FIRST_INDEX_ON[level]; index <= Board.LAST_INDEX_ON[level]; index++) {
                Assertions.assertFalse(this.board.getPositions().get(index).isSupported());
            }
        }
    }
}