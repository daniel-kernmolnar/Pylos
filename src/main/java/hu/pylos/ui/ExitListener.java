package hu.pylos.ui;

import hu.pylos.model.Game;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class ExitListener extends WindowAdapter implements ActionListener {
    private final Game game;
    private final JFrame gameFrame;
    private final BotTurnRunner botTurnRunner;

    public ExitListener(Game game, JFrame gameFrame, BotTurnRunner botTurnRunner) {
        this.game = game;
        this.gameFrame = gameFrame;
        this.botTurnRunner = botTurnRunner;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.exitIfConfirmed();
    }

    @Override
    public void windowClosing(WindowEvent windowEvent) {
        this.exitIfConfirmed();
    }

    private void exitIfConfirmed() {
        this.botTurnRunner.stop();

        if (this.game.isInProgress()) {
            Object[] options = {"Mentés", "Mentés nélkül", "Mégse"};
            int answer = JOptionPane.showOptionDialog(
                    this.gameFrame,
                    "Folyamatban lévő játék van. Szeretnéd menteni kilépés előtt?",
                    "Kilépés",
                    JOptionPane.YES_NO_CANCEL_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            if (answer == 0) {
                if (!SaveGameListener.saveWithDialog(this.game, this.gameFrame)) {
                    this.botTurnRunner.startIfNeeded();
                    return;
                }
            } else if (answer != 1) {
                this.botTurnRunner.startIfNeeded();
                return;
            }
        }

        System.exit(0);
    }
}