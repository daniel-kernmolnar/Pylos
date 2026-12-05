package hu.pylos.ui;

import hu.pylos.model.Game;

import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;

public class StatusLabelListener extends MouseAdapter {
    private final Game game;
    private final StatusLabel statusLabel;

    public StatusLabelListener(Game game, StatusLabel statusLabel) {
        this.game = game;
        this.statusLabel = statusLabel;
    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {
        this.statusLabel.update(this.game);
    }
}