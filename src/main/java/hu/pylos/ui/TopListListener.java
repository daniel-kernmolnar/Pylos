package hu.pylos.ui;

import hu.pylos.model.Game;
import hu.pylos.model.GameResult;

import javax.swing.*;
import java.util.List;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TopListListener implements ActionListener {
    private final Game game;
    private final JFrame parent;
    private final BotTurnRunner botTurnRunner;

    public TopListListener(Game game, JFrame parent, BotTurnRunner botTurnRunner) {
        this.game = game;
        this.parent = parent;
        this.botTurnRunner = botTurnRunner;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.botTurnRunner.stop();
        try {
            List<GameResult> topGames = this.game.topGames();

            JTextArea textArea = getTextArea(topGames);

            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new java.awt.Dimension(500, 300));
            JOptionPane.showMessageDialog(this.parent, scrollPane, "Toplista", JOptionPane.PLAIN_MESSAGE);
        } finally {
            this.botTurnRunner.startIfNeeded();
        }
    }

    private JTextArea getTextArea(List<GameResult> topGames) {
        String text = "";

        if (topGames.isEmpty()) {
            text = "Még nincs befejezett játék.";
        } else {
            for (int index = 0; index < topGames.size(); index++) {
                GameResult result = topGames.get(index);

                text += (index + 1) + ". " + result.winnerName() + " - " + result.turnsPlayed() + " kör (" + result.whitePlayerName() + " vs. " + result.blackPlayerName() + ")\n";
            }
        }

        JTextArea textArea = new JTextArea(text);
        textArea.setEditable(false);
        textArea.setLineWrap(true);

        return textArea;
    }
}