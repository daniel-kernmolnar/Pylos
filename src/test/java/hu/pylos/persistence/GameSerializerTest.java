package hu.pylos.persistence;

import hu.pylos.model.Game;
import hu.pylos.model.Board;

import java.nio.file.Path;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.io.TempDir;

public class GameSerializerTest {

    @Test
    void saveAndLoadPreservesGameState(@TempDir Path tempDir) throws IOException {
        Game original = new Game();
        Board board = original.board();
        original.getWhitePlayer().setName("Anna");
        original.getBlackPlayer().setName("Bot");
        original.getBlackPlayer().setBot(true);
        original.set(board.getPositionAt(0, 0, 0)); // Anna
        original.set(board.getPositionAt(0, 0, 1)); // Bot

        Path saveFile = tempDir.resolve("test_save.json");
        GameSerializer.save(original, saveFile);

        Game loaded = new Game();
        Board loadedBoard = loaded.board();
        GameSerializer.load(loaded, saveFile);

        Assertions.assertEquals("Anna", loaded.getWhitePlayer().getName());
        Assertions.assertFalse(loaded.getWhitePlayer().isBot());
        Assertions.assertEquals(14, loaded.getWhitePlayer().getReserve());

        Assertions.assertEquals("Bot", loaded.getBlackPlayer().getName());
        Assertions.assertTrue(loaded.getBlackPlayer().isBot());
        Assertions.assertEquals(14, loaded.getBlackPlayer().getReserve());

        Assertions.assertEquals(loaded.getWhitePlayer(), loaded.currentPlayer());
        Assertions.assertEquals(2, loaded.turnsPlayed());
        Assertions.assertEquals(loaded.getWhitePlayer(), loadedBoard.getPositionAt(0, 0, 0).getPlayer());
        Assertions.assertEquals(loaded.getBlackPlayer(), loadedBoard.getPositionAt(0, 0, 1).getPlayer());
    }

    @Test
    void loadThrowsIOExceptionForMissingFile(@TempDir Path tempDir) {
        Game game = new Game();
        Path missingFile = tempDir.resolve("does_not_exist.json");

        Assertions.assertThrows(IOException.class, () -> GameSerializer.load(game, missingFile));
    }
}