package hu.pylos.ui;

import hu.pylos.model.Game;

import java.awt.*;
import javax.swing.*;

public class GameFrame extends JFrame {
    public GameFrame(Game game) {
        super("Pylos");

        this.initializeGameFrame();

        BoardPanel boardPanel = new BoardPanel(game.board());
        boardPanel.addMouseListener(new BoardPanelPressListener(game, boardPanel));
        this.add(boardPanel);

        StatusLabel statusLabel = new StatusLabel();
        statusLabel.update(game);
        boardPanel.addMouseListener(new StatusLabelListener(game, statusLabel));

        FinishRemoveButton finishRemoveButton = new FinishRemoveButton();
        finishRemoveButton.updateVisibility(game);

        BotTurnRunner botTurnRunner = new BotTurnRunner(game, boardPanel, statusLabel, finishRemoveButton);
        boardPanel.addMouseListener(botTurnRunner);

        FinishRemoveListener finishRemoveListener = new FinishRemoveListener(game, statusLabel, finishRemoveButton);
        finishRemoveButton.addActionListener(finishRemoveListener);
        finishRemoveButton.addActionListener(botTurnRunner);
        boardPanel.addMouseListener(finishRemoveListener);

        JMenuItem undoMenuItem = new JMenuItem("Undo");
        undoMenuItem.addActionListener(new UndoListener(game, boardPanel, statusLabel, finishRemoveButton, botTurnRunner));

        JMenuItem newGameMenuItem = new JMenuItem("Új játék");
        newGameMenuItem.addActionListener(new NewGameListener(game, boardPanel, statusLabel, finishRemoveButton, botTurnRunner));

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(statusLabel, BorderLayout.CENTER);
        bottomPanel.add(finishRemoveButton, BorderLayout.EAST);
        this.add(bottomPanel, BorderLayout.SOUTH);

        this.createMenuBar(game, undoMenuItem, newGameMenuItem, boardPanel, statusLabel, finishRemoveButton, botTurnRunner);

        this.addWindowListener(new ExitListener(game, this, botTurnRunner));

        this.setVisible(true);

        this.promptForInitialNames(game, boardPanel, statusLabel, finishRemoveButton, botTurnRunner);
    }

    private void promptForInitialNames(Game game, BoardPanel boardPanel, StatusLabel statusLabel, FinishRemoveButton finishRemovalButton, BotTurnRunner botTurnRunner) {
        PlayerNameDialog.Names names = PlayerNameDialog.ask(this, game.getWhitePlayer().getName(), game.getWhitePlayer().isBot(), game.getBlackPlayer().getName(), game.getBlackPlayer().isBot());

        if (names == null) {
            this.dispose();

            return;
        }

        game.getWhitePlayer().setName(names.white());
        game.getWhitePlayer().setBot(names.whiteBot());
        game.getBlackPlayer().setName(names.black());
        game.getBlackPlayer().setBot(names.blackBot());

        boardPanel.setSelectedPosition(null);

        boardPanel.repaint();

        statusLabel.update(game);

        finishRemovalButton.updateVisibility(game);

        botTurnRunner.startIfNeeded();
    }

    private void initializeGameFrame() {
        this.setSize(800, 600);

        this.setResizable(true);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
    }

    private void createMenuBar(Game game, JMenuItem undoMenuItem, JMenuItem newGameMenuItem, BoardPanel boardPanel, StatusLabel statusLabel, FinishRemoveButton finishRemoveButton, BotTurnRunner botTurnRunner) {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = createFileMenu(game, boardPanel, statusLabel, finishRemoveButton, botTurnRunner);
        JMenu gameMenu = createGameMenu(game, undoMenuItem, newGameMenuItem, botTurnRunner);
        JMenu helpMenu = createHelpMenu(botTurnRunner);

        menuBar.add(fileMenu);
        menuBar.add(gameMenu);
        menuBar.add(helpMenu);

        this.setJMenuBar(menuBar);
    }

    private JMenu createFileMenu(Game game, BoardPanel boardPanel, StatusLabel statusLabel, FinishRemoveButton finishRemoveButton, BotTurnRunner botTurnRunner) {
        JMenu fileMenu = new JMenu("Fájl");
        fileMenu.addMenuListener(new GameMenuListener(botTurnRunner));

        JMenuItem saveMenuItem = new JMenuItem("Mentés");
        saveMenuItem.addActionListener(new SaveGameListener(game, this, botTurnRunner));
        fileMenu.add(saveMenuItem);

        JMenuItem loadMenuItem = new JMenuItem("Betöltés");
        loadMenuItem.addActionListener(new LoadGameListener(game, this, boardPanel, statusLabel, finishRemoveButton, botTurnRunner));
        fileMenu.add(loadMenuItem);

        return fileMenu;
    }

    private JMenu createGameMenu(Game game, JMenuItem undoMenuItem, JMenuItem newGameMenuItem, BotTurnRunner botTurnRunner) {
        JMenu gameMenu = new JMenu("Játék");
        gameMenu.addMenuListener(new GameMenuListener(game, undoMenuItem, botTurnRunner));
        gameMenu.add(undoMenuItem);
        gameMenu.add(newGameMenuItem);

        JMenuItem topListMenuItem = new JMenuItem("Toplista");
        topListMenuItem.addActionListener(new TopListListener(game, this, botTurnRunner));
        gameMenu.add(topListMenuItem);

        JMenuItem historyMenuItem = new JMenuItem("Előzmények");
        historyMenuItem.addActionListener(new HistoryListener(game, this, botTurnRunner));
        gameMenu.add(historyMenuItem);

        JMenuItem exitMenuItem = new JMenuItem("Kilépés");
        exitMenuItem.addActionListener(new ExitListener(game, this, botTurnRunner));
        gameMenu.add(exitMenuItem);

        return gameMenu;
    }

    private JMenu createHelpMenu(BotTurnRunner botTurnRunner) {
        JMenu helpMenu = new JMenu("Súgó");
        helpMenu.addMenuListener(new GameMenuListener(botTurnRunner));

        JMenuItem rulesMenuItem = new JMenuItem("Játékszabályok");
        rulesMenuItem.addActionListener(new RulesListener(this, botTurnRunner));
        helpMenu.add(rulesMenuItem);

        return helpMenu;
    }
}