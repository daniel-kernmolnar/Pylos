package hu.pylos.ui;

import hu.pylos.model.Game;

import javax.swing.*;
import java.util.Random;
import java.awt.event.MouseEvent;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.ActionListener;

public class BotTurnRunner extends MouseAdapter implements ActionListener {
    private final Game game;
    private final Random random;

    private final BoardPanel boardPanel;
    private final StatusLabel statusLabel;
    private final FinishRemoveButton finishRemoveButton;

    private boolean paused;

    private final Timer timer;

    public BotTurnRunner(Game game, BoardPanel boardPanel, StatusLabel statusLabel, FinishRemoveButton finishRemoveButton) {
        this.game = game;
        this.random = new Random();

        this.boardPanel = boardPanel;
        this.statusLabel = statusLabel;
        this.finishRemoveButton = finishRemoveButton;

        this.paused = false;

        this.timer = new Timer(1000, this);
        this.timer.setInitialDelay(350);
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

            JOptionPane.showMessageDialog(this.boardPanel, "A bot nem talált szabályos lépést.", "Hibás játékállapot", JOptionPane.ERROR_MESSAGE);

            return;
        }

        this.boardPanel.repaint();
        this.statusLabel.update(this.game);
        this.finishRemoveButton.updateVisibility(this.game);

        if (this.game.winner() != null) {
            this.timer.stop();

            JOptionPane.showMessageDialog(this.boardPanel, "Győztes: " + this.game.winner().getName(), "Vége a játéknak.", JOptionPane.INFORMATION_MESSAGE);
        } else if (!this.game.currentPlayer().isBot()) {
            this.timer.stop();
        }
    }
}