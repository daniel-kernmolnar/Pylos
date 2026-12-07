package hu.pylos.ui;

import hu.pylos.model.Game;
import hu.pylos.persistence.GameSerializer;

import java.awt.*;
import java.io.File;
import javax.swing.*;
import java.io.IOException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.filechooser.FileNameExtensionFilter;

public class SaveGameListener implements ActionListener {
    private final Game game;
    private final JFrame parent;
    private final BotTurnRunner botTurnRunner;

    public SaveGameListener(Game game, JFrame parent, BotTurnRunner botTurnRunner) {
        this.game = game;
        this.parent = parent;
        this.botTurnRunner = botTurnRunner;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.botTurnRunner.stop();

        try {
            saveWithDialog(this.game, this.parent);
        } finally {
            this.botTurnRunner.startIfNeeded();
        }
    }

    public static boolean saveWithDialog(Game game, Component parent) {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("JSON fájlok (*.json)", "json"));

        if (chooser.showSaveDialog(parent) != JFileChooser.APPROVE_OPTION) {
            return false;
        }

        File file = chooser.getSelectedFile();
        if (!file.getName().toLowerCase().endsWith(".json")) {
            file = new File(file.getParentFile(), file.getName() + ".json");
        }

        try {
            GameSerializer.save(game, file.toPath());
            JOptionPane.showMessageDialog(parent, "A játékállás sikeresen elmentve.", "Mentés", JOptionPane.INFORMATION_MESSAGE);

            return true;
        } catch (IOException e) {
            JOptionPane.showMessageDialog(parent, "A fájl mentése sikertelen:\n" + e.getMessage(), "Mentési hiba", JOptionPane.ERROR_MESSAGE);

            return false;
        }
    }
}