package hu.pylos.ui;

import javax.swing.*;
import java.awt.*;

public final class PlayerNameDialog {
    private PlayerNameDialog() {
    }

    public static Names ask(Component parent, String whiteDefault, boolean whiteBotDefault, String blackDefault, boolean blackBotDefault) {
        JTextField whiteName = new JTextField(whiteDefault, 16);
        JCheckBox whiteBot = new JCheckBox("Bot", whiteBotDefault);
        JTextField blackName = new JTextField(blackDefault, 16);
        JCheckBox blackBot = new JCheckBox("Bot", blackBotDefault);

        JPanel players = new JPanel(new GridLayout(2, 1, 0, 8));
        players.add(createPlayerRow("Világos:", whiteName, whiteBot));
        players.add(createPlayerRow("Sötét:", blackName, blackBot));

        while (true) {
            int result = JOptionPane.showConfirmDialog(parent, players, "Játékosok", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

            if (result != JOptionPane.OK_OPTION) {
                return null;
            }

            String white = whiteName.getText().trim();
            String black = blackName.getText().trim();
            if (!white.isEmpty() && !black.isEmpty()) {
                return new Names(white, whiteBot.isSelected(), black, blackBot.isSelected());
            }

            JOptionPane.showMessageDialog(
                    parent, "A játékosnevek nem lehetnek üresek.", "Hibás név", JOptionPane.WARNING_MESSAGE);
        }
    }

    private static JPanel createPlayerRow(String label, JTextField name, JCheckBox bot) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row.add(new JLabel(label));
        row.add(name);
        row.add(bot);
        return row;
    }

    public static final class Names {
        private final String white;
        private final boolean whiteBot;
        private final String black;
        private final boolean blackBot;

        public Names(String white, boolean whiteBot, String black, boolean blackBot) {
            this.white = white;
            this.whiteBot = whiteBot;
            this.black = black;
            this.blackBot = blackBot;
        }

        public String white() {
            return this.white;
        }

        public boolean whiteBot() {
            return this.whiteBot;
        }

        public String black() {
            return this.black;
        }

        public boolean blackBot() {
            return this.blackBot;
        }
    }
}
