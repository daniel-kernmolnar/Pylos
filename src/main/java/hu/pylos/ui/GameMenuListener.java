package hu.pylos.ui;

import hu.pylos.model.Game;

import javax.swing.*;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;

public class GameMenuListener implements MenuListener {
    private final Game game;
    private final JMenuItem undoMenuItem;
    private final BotTurnRunner botTurnRunner;

    public GameMenuListener(Game game, JMenuItem undoMenuItem, BotTurnRunner botTurnRunner) {
        this.game = game;
        this.undoMenuItem = undoMenuItem;
        this.botTurnRunner = botTurnRunner;
    }

    public GameMenuListener(BotTurnRunner botTurnRunner) {
        this(null, null, botTurnRunner);
    }

    @Override
    public void menuSelected(MenuEvent menuEvent) {
        this.botTurnRunner.stop();

        if (this.game != null && this.undoMenuItem != null) {
            this.undoMenuItem.setEnabled(this.game.canUndo());
        }
    }

    @Override
    public void menuDeselected(MenuEvent menuEvent) {
        this.botTurnRunner.startIfNeeded();
    }

    @Override
    public void menuCanceled(MenuEvent menuEvent) {
        this.botTurnRunner.startIfNeeded();
    }
}