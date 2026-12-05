package hu.pylos;

import hu.pylos.model.Game;
import hu.pylos.model.Board;
import hu.pylos.model.Player;
import hu.pylos.ui.GameFrame;

public class Pylos {
    public static void main(String[] args) {
        Player white = new Player("Anna");
        Player black = new Player("Bob");

        Board board = new Board();

        Game game = new Game(board, white, black);

        new GameFrame(game);
    }
}