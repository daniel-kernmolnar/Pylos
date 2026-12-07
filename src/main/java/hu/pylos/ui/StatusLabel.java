package hu.pylos.ui;

import hu.pylos.model.Game;
import hu.pylos.model.Player;

import javax.swing.*;

public class StatusLabel extends JLabel {
    public StatusLabel() {
        this.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
    }

    public void update(Game game) {
        Player white = game.getWhitePlayer();
        Player black = game.getBlackPlayer();

        String turnText;

        if (game.winner() != null) {
            turnText = "Játék vége! A győztes: " + game.winner().name();
        } else if (game.canRemove()) {
            turnText = game.currentPlayer().name() + " négyzetet alkotott, visszavehet még legfeljebb "
                    + game.removalsLeft() + " golyót";
        } else {
            turnText = "Soron következő: " + game.currentPlayer().name();
        }

        this.setText(turnText
                + "   |   Világos (" + white.name() + "): " + white.getReserve()
                + "   |   Sötét (" + black.name() + "): " + black.getReserve());
    }
}