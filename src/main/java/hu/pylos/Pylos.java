package hu.pylos;

import hu.pylos.model.Game;
import hu.pylos.model.Board;
import hu.pylos.model.Player;
import hu.pylos.ui.GameFrame;

import javax.swing.SwingUtilities;

public class Pylos {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Player white = new Player("Világos");
            Player black = new Player("Sötét");

            Game game = new Game(new Board(), white, black);

            new GameFrame(game);
        });
    }
}