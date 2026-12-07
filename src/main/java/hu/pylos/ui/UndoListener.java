package hu.pylos.ui;

import hu.pylos.model.Game;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class UndoListener implements ActionListener {
    private final Game game;
    private final BoardPanel boardPanel;
    private final StatusLabel statusLabel;
    private final FinishRemoveButton finishRemoveButton;
    private final BotTurnRunner botTurnRunner;

    public UndoListener(Game game, BoardPanel boardPanel, StatusLabel statusLabel,
                        FinishRemoveButton finishRemoveButton, BotTurnRunner botTurnRunner) {
        this.game = game;
        this.boardPanel = boardPanel;
        this.statusLabel = statusLabel;
        this.finishRemoveButton = finishRemoveButton;
        this.botTurnRunner = botTurnRunner;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (this.game.undo()) {
            boolean bothBots = this.game.getWhitePlayer().isBot() && this.game.getBlackPlayer().isBot();

            if (!bothBots) {
                while (this.game.currentPlayer().isBot() && this.game.canUndo()) {
                    this.game.undo();
                }
            }

            if (this.game.currentPlayer().isBot()) {
                this.botTurnRunner.pause();
            }

            this.boardPanel.setSelectedPosition(null);
            this.boardPanel.repaint();
            this.statusLabel.update(this.game);
            this.finishRemoveButton.updateVisibility(this.game);
        }
    }
}