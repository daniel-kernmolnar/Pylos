package hu.pylos.ui;

import hu.pylos.model.Game;

import javax.swing.*;

public class FinishRemoveButton extends JButton {
    public FinishRemoveButton() {
        super("Visszavétel befejezése");
    }

    public void updateVisibility(Game game) {
        this.setVisible(game.canRemove() && !game.currentPlayer().isBot());
    }
}