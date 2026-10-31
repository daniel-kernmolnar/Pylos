package hu.pylos.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class BoardTest {
    @Test
    public void boardIsEmptyWhenCreated() {
        Board board = new Board();

        Assertions.assertTrue(board.isEmpty());
    }
}