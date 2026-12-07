package hu.pylos.ui;

import hu.pylos.model.Game;
import hu.pylos.persistence.GameSerializer;

import java.io.File;
import javax.swing.*;
import java.io.IOException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.filechooser.FileNameExtensionFilter;

public class LoadGameListener implements ActionListener {
    private final Game game;
    private final JFrame parent;

    private final BoardPanel boardPanel;
    private final StatusLabel statusLabel;
    private final FinishRemoveButton finishRemoveButton;

    private final BotTurnRunner botTurnRunner;

    public LoadGameListener(Game game, JFrame parent, BoardPanel boardPanel, StatusLabel statusLabel, FinishRemoveButton finishRemoveButton, BotTurnRunner botTurnRunner) {
        this.game = game;
        this.parent = parent;

        this.boardPanel = boardPanel;
        this.statusLabel = statusLabel;
        this.finishRemoveButton = finishRemoveButton;

        this.botTurnRunner = botTurnRunner;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.botTurnRunner.stop();

        try {
            JFileChooser chooser = new JFileChooser();
            chooser.setFileFilter(new FileNameExtensionFilter("JSON fájlok (*.json)", "json"));
            if (chooser.showOpenDialog(this.parent) != JFileChooser.APPROVE_OPTION) {
                return;
            }

            File file = chooser.getSelectedFile();
            GameSerializer.load(this.game, file.toPath());

            this.boardPanel.setSelectedPosition(null);
            this.boardPanel.repaint();
            this.statusLabel.update(this.game);
            this.finishRemoveButton.updateVisibility(this.game);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this.parent, "A fájl betöltése sikertelen:\n" + e.getMessage(), "Betöltési hiba", JOptionPane.ERROR_MESSAGE);
        } finally {
            this.botTurnRunner.startIfNeeded();
        }
    }
}