package hu.pylos.ui;

import hu.pylos.model.Game;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FinishRemoveListener implements ActionListener {
    private final Game game;
    private final StatusLabel statusLabel;

    public FinishRemoveListener(Game game, StatusLabel statusLabel) {
        this.game = game;
        this.statusLabel = statusLabel;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.game.finishRemove();

        this.statusLabel.update(this.game);
    }
}