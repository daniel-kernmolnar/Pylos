package hu.pylos.ui;

import hu.pylos.model.Game;
import hu.pylos.model.GameResult;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class HistoryListener implements ActionListener {
    private final Game game;
    private final JFrame parent;
    private final BotTurnRunner botTurnRunner;

    public HistoryListener(Game game, JFrame parent, BotTurnRunner botTurnRunner) {
        this.game = game;
        this.parent = parent;
        this.botTurnRunner = botTurnRunner;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.botTurnRunner.stop();
        try {
            List<GameResult> results = this.game.completedGames();
            String text = "";

            if (results.isEmpty()) {
                text = "Még nincs befejezett játék.";
            } else {
                for (int index = 0; index < results.size(); index++) {
                    GameResult result = results.get(index);
                    text += (index + 1) + ". "
                            + result.whitePlayerName() + " vs. " + result.blackPlayerName()
                            + " — Győztes: " + result.winnerName()
                            + " — Körök: " + result.turnsPlayed() + "\n";
                }
            }

            JTextArea textArea = new JTextArea(text);
            textArea.setEditable(false);
            textArea.setLineWrap(true);
            textArea.setWrapStyleWord(true);

            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new java.awt.Dimension(500, 300));

            JOptionPane.showMessageDialog(this.parent, scrollPane, "Előzmények", JOptionPane.PLAIN_MESSAGE);
        } finally {
            this.botTurnRunner.startIfNeeded();
        }
    }
}