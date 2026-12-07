package hu.pylos.ui;

import hu.pylos.model.Game;
import hu.pylos.model.Player;

import javax.swing.*;

public class StatusLabel extends JLabel {
    public StatusLabel() {
        this.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
    }

    public void update(Game game) {
        Player white = game.getWhitePlayer();
        Player black = game.getBlackPlayer();

        String turnText;

        if (game.winner() != null) {
            turnText = "Játék vége! A győztes: " + game.winner().getName();
        } else if (game.canRemove()) {
            turnText = game.currentPlayer().getName() + " négyzetet alkotott, visszavehet még legfeljebb " + game.removalsLeft() + " golyót";
        } else {
            turnText = "Soron következő: " + game.currentPlayer().getName();
        }

        this.setText(turnText + "   |   Világos (" + white.getName() + "): " + white.getReserve() + "   |   Sötét (" + black.getName() + "): " + black.getReserve());
    }
}