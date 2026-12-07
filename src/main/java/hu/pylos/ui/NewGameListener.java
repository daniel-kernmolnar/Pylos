package hu.pylos.ui;

import hu.pylos.model.Game;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class NewGameListener implements ActionListener {
    private final Game game;
    private final BoardPanel boardPanel;
    private final StatusLabel statusLabel;
    private final FinishRemoveButton finishRemoveButton;
    private final BotTurnRunner botTurnRunner;

    public NewGameListener(Game game, BoardPanel boardPanel, StatusLabel statusLabel, FinishRemoveButton finishRemoveButton, BotTurnRunner botTurnRunner) {
        this.game = game;
        this.boardPanel = boardPanel;
        this.statusLabel = statusLabel;
        this.finishRemoveButton = finishRemoveButton;
        this.botTurnRunner = botTurnRunner;
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        this.botTurnRunner.stop();
        try {
            if (this.game.isInProgress()) {
                Object[] options = {"Mentés", "Mentés nélkül", "Mégse"};
                int answer = JOptionPane.showOptionDialog(
                        this.boardPanel,
                        "Folyamatban lévő játék van. Szeretnéd menteni az új játék indítása előtt?",
                        "Új játék",
                        JOptionPane.YES_NO_CANCEL_OPTION,
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        options,
                        options[0]
                );

                if (answer == 0) {
                    if (!SaveGameListener.saveWithDialog(this.game, this.boardPanel)) {
                        return;
                    }
                } else if (answer != 1) {
                    return;
                }
            }

            PlayerNameDialog.Names names = PlayerNameDialog.ask(
                    this.boardPanel,
                    this.game.getWhitePlayer().getName(), this.game.getWhitePlayer().isBot(),
                    this.game.getBlackPlayer().getName(), this.game.getBlackPlayer().isBot());

            if (names == null) {
                return;
            }

            this.game.getWhitePlayer().setName(names.white());
            this.game.getWhitePlayer().setBot(names.whiteBot());
            this.game.getBlackPlayer().setName(names.black());
            this.game.getBlackPlayer().setBot(names.blackBot());
            this.game.newGame();
            this.boardPanel.setSelectedPosition(null);
            this.boardPanel.repaint();
            this.statusLabel.update(this.game);
            this.finishRemoveButton.updateVisibility(this.game);
        } finally {
            this.botTurnRunner.startIfNeeded();
        }
    }
}