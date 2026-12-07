package hu.pylos.ui;

import hu.pylos.model.Game;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;

public class BotTurnRunner extends MouseAdapter implements ActionListener {
    private final Game game;
    private final BoardPanel boardPanel;
    private final StatusLabel statusLabel;
    private final FinishRemoveButton finishRemoveButton;
    private final Random random;
    private final Timer timer;
    private boolean paused;

    public BotTurnRunner(Game game, BoardPanel boardPanel, StatusLabel statusLabel,
                         FinishRemoveButton finishRemoveButton) {
        this.game = game;
        this.boardPanel = boardPanel;
        this.statusLabel = statusLabel;
        this.finishRemoveButton = finishRemoveButton;
        this.random = new Random();
        this.timer = new Timer(350, this);
        this.timer.setInitialDelay(350);
        this.paused = false;
    }

    public void startIfNeeded() {
        if (!this.paused && this.game.winner() == null && this.game.currentPlayer().isBot()) {
            this.timer.start();
        } else {
            this.timer.stop();
        }
    }

    public void stop() {
        this.timer.stop();
    }

    public void pause() {
        this.paused = true;
        this.timer.stop();
    }

    public void resume() {
        this.paused = false;
        this.startIfNeeded();
    }

    @Override
    public void mouseReleased(MouseEvent event) {
        this.resume();
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getSource() != this.timer) {
            this.startIfNeeded();
            return;
        }

        if (this.paused || this.game.winner() != null || !this.game.currentPlayer().isBot()) {
            this.timer.stop();
            return;
        }

        if (this.game.removalsLeft() > 0) {
            this.game.finishRemove();
        } else if (!this.game.playRandomMove(this.random)) {
            this.timer.stop();
            JOptionPane.showMessageDialog(
                    this.boardPanel, "A bot nem talált szabályos lépést.", "Hibás játékállapot",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        this.boardPanel.repaint();
        this.statusLabel.update(this.game);
        this.finishRemoveButton.updateVisibility(this.game);

        if (this.game.winner() != null) {
            this.timer.stop();
            JOptionPane.showMessageDialog(
                    this.boardPanel, "Győztes: " + this.game.winner().name(),
                    "Vége a játéknak.", JOptionPane.INFORMATION_MESSAGE);
        } else if (!this.game.currentPlayer().isBot()) {
            this.timer.stop();
        }
    }
}