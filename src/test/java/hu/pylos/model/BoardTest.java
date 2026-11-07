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

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15})
    public void groundLevelBitIndexesAreSupportedWhenBoardIsCreated(int index) {
        Assertions.assertTrue(this.board.isSupported(index));
    }

    @ParameterizedTest
    @ValueSource(ints = {16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29})
    public void aboveGroundLevelBitIndexesAreNotSupportedWhenBoardIsCreated(int index) {
        Assertions.assertFalse(this.board.isSupported(index));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 30, 31})
    public void shouldRejectInvalidIndexesWhenCheckingSupport(int index) {
        Assertions.assertThrows(IllegalArgumentException.class, () -> this.board.isSupported(index));
    }
}