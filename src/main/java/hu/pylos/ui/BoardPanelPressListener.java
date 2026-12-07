package hu.pylos.ui;

import hu.pylos.model.Game;
import hu.pylos.model.Position;

import javax.swing.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;

public class BoardPanelPressListener extends MouseAdapter {
    private final Game game;
    private final BoardPanel boardPanel;

    public BoardPanelPressListener(Game game, BoardPanel boardPanel) {
        this.game = game;
        this.boardPanel = boardPanel;
    }

    @Override
    public void mousePressed(MouseEvent event) {
        Position pressedPosition = this.boardPanel.positionAt(event.getX(), event.getY());

        if (pressedPosition == null || this.game.winner() != null || this.game.currentPlayer().isBot()) {
            return;
        }

        if (this.game.removalsLeft() > 0) {
            if (!this.game.remove(pressedPosition)) {
                JOptionPane.showMessageDialog(this.boardPanel, "Csak saját, szabadon álló golyót vehetsz vissza.", "Érvénytelen visszavétel.", JOptionPane.WARNING_MESSAGE);

                return;
            }

            this.boardPanel.repaint();

            if (this.game.winner() != null) {
                JOptionPane.showMessageDialog(this.boardPanel, "Győztes: " + this.game.winner().getName(), "Vége a játéknak.", JOptionPane.INFORMATION_MESSAGE);
            }

            return;
        }

        Position selectedPosition = this.boardPanel.getSelectedPosition();

        if (!pressedPosition.isEmpty()) {
            if (pressedPosition == selectedPosition) {
                this.boardPanel.setSelectedPosition(null);
            } else if (pressedPosition.getPlayer() != this.game.currentPlayer()) {
                JOptionPane.showMessageDialog(this.boardPanel, "Csak a saját golyódat jelölheted ki.", "Érvénytelen kijelölés", JOptionPane.WARNING_MESSAGE);

                return;
            } else if (pressedPosition.isSupporter()) {
                JOptionPane.showMessageDialog(this.boardPanel, "Ez a golyó másik golyót támaszt alá, nem mozgatható.", "Érvénytelen kijelölés", JOptionPane.WARNING_MESSAGE);

                return;
            } else {
                this.boardPanel.setSelectedPosition(pressedPosition);
            }

            this.boardPanel.repaint();

            return;
        }

        if (selectedPosition == null) {
            if (!this.game.set(pressedPosition)) {
                JOptionPane.showMessageDialog(this.boardPanel, "Ide nem helyezhető golyó.", "Érvénytelen lépés", JOptionPane.WARNING_MESSAGE);

                return;
            }
        } else {
            if (!this.game.raise(selectedPosition, pressedPosition)) {
                JOptionPane.showMessageDialog(this.boardPanel, "Ide nem helyezhető át a golyó.", "Érvénytelen lépés", JOptionPane.WARNING_MESSAGE);

                return;
            }
        }

        this.boardPanel.setSelectedPosition(null);

        this.boardPanel.repaint();

        if (this.game.winner() != null) {
            JOptionPane.showMessageDialog(this.boardPanel, "Győztes: " + this.game.winner().getName(), "Vége a játéknak.", JOptionPane.INFORMATION_MESSAGE);
        }

        this.boardPanel.repaint();
    }
}