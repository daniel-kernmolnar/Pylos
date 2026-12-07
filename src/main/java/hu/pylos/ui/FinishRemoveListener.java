package hu.pylos.ui;

import hu.pylos.model.Game;

import javax.swing.*;
import java.awt.event.MouseEvent;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.ActionListener;

public class FinishRemoveListener extends MouseAdapter implements ActionListener {
    private final Game game;
    private final StatusLabel statusLabel;
    private final FinishRemoveButton finishRemoveButton;

    public FinishRemoveListener(Game game, StatusLabel statusLabel, FinishRemoveButton finishRemoveButton) {
        this.game = game;
        this.statusLabel = statusLabel;
        this.finishRemoveButton = finishRemoveButton;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.game.finishRemove();

        this.statusLabel.update(this.game);
        this.finishRemoveButton.updateVisibility(this.game);

        if (this.game.winner() != null) {
            JOptionPane.showMessageDialog(this.finishRemoveButton, "Győztes: " + this.game.winner().getName(), "Vége a játéknak.", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {
        this.finishRemoveButton.updateVisibility(this.game);
    }
}