package hu.pylos.persistence;

import hu.pylos.model.Board;
import hu.pylos.model.Game;
import hu.pylos.model.Player;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;

public class GameSerializerTest {

    @Test
    void saveAndLoadPreservesGameState(@TempDir Path tempDir) throws IOException {
        Board board = new Board();
        Game original = new Game(board, new Player("Anna", false), new Player("Bot", true));
        original.set(board.getPositionAt(0, 0, 0)); // Anna
        original.set(board.getPositionAt(0, 0, 1)); // Bot

        Path saveFile = tempDir.resolve("test_save.json");
        GameSerializer.save(original, saveFile);

        Board loadedBoard = new Board();
        Game loaded = new Game(loadedBoard, new Player("X"), new Player("Y"));
        GameSerializer.load(loaded, saveFile);

        Assertions.assertEquals("Anna", loaded.getWhitePlayer().name());
        Assertions.assertFalse(loaded.getWhitePlayer().isBot());
        Assertions.assertEquals(14, loaded.getWhitePlayer().getReserve());

        Assertions.assertEquals("Bot", loaded.getBlackPlayer().name());
        Assertions.assertTrue(loaded.getBlackPlayer().isBot());
        Assertions.assertEquals(14, loaded.getBlackPlayer().getReserve());

        Assertions.assertEquals(loaded.getWhitePlayer(), loaded.currentPlayer());
        Assertions.assertEquals(2, loaded.turnsPlayed());
        Assertions.assertEquals(loaded.getWhitePlayer(), loadedBoard.getPositionAt(0, 0, 0).getPlayer());
        Assertions.assertEquals(loaded.getBlackPlayer(), loadedBoard.getPositionAt(0, 0, 1).getPlayer());
    }

    @Test
    void loadThrowsIOExceptionForMissingFile(@TempDir Path tempDir) {
        Game game = new Game(new Board(), new Player("A"), new Player("B"));
        Path missingFile = tempDir.resolve("does_not_exist.json");

        Assertions.assertThrows(IOException.class, () -> GameSerializer.load(game, missingFile));
    }
}