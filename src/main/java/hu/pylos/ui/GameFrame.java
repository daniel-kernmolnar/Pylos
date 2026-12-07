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

        FinishRemoveButton finishRemovalButton = new FinishRemoveButton();
        finishRemovalButton.updateVisibility(game);

        BotTurnRunner botTurnRunner = new BotTurnRunner(game, boardPanel, statusLabel, finishRemovalButton);
        boardPanel.addMouseListener(botTurnRunner);

        FinishRemoveListener finishRemoveListener = new FinishRemoveListener(game, statusLabel, finishRemovalButton);
        finishRemovalButton.addActionListener(finishRemoveListener);
        finishRemovalButton.addActionListener(botTurnRunner);
        boardPanel.addMouseListener(finishRemoveListener);

        JMenuItem undoMenuItem = new JMenuItem("Undo");
        undoMenuItem.addActionListener(new UndoListener(game, boardPanel, statusLabel, finishRemovalButton, botTurnRunner));

        JMenuItem newGameMenuItem = new JMenuItem("Új játék");
        newGameMenuItem.addActionListener(new NewGameListener(game, boardPanel, statusLabel, finishRemovalButton, botTurnRunner));

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(statusLabel, BorderLayout.CENTER);
        bottomPanel.add(finishRemovalButton, BorderLayout.EAST);
        this.add(bottomPanel, BorderLayout.SOUTH);

        this.createMenuBar(game, undoMenuItem, newGameMenuItem, boardPanel, statusLabel, finishRemovalButton, botTurnRunner);

        this.addWindowListener(new ExitListener(game, this, botTurnRunner));
        this.setVisible(true);

        this.promptForInitialNames(game, boardPanel, statusLabel, finishRemovalButton, undoMenuItem, botTurnRunner);
    }

    private void promptForInitialNames(Game game, BoardPanel boardPanel, StatusLabel statusLabel, FinishRemoveButton finishRemovalButton, JMenuItem undoMenuItem, BotTurnRunner botTurnRunner) {
        PlayerNameDialog.Names names = PlayerNameDialog.ask(this, game.getWhitePlayer().name(), game.getWhitePlayer().isBot(), game.getBlackPlayer().name(), game.getBlackPlayer().isBot());

        if (names == null) {
            this.dispose();
            return;
        }

        game.newGame(names.white(), names.whiteBot(), names.black(), names.blackBot());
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
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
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
        rulesMenuItem.addActionListener(actionEvent -> this.showGameRules(botTurnRunner));
        helpMenu.add(rulesMenuItem);

        return helpMenu;
    }

    private void showGameRules(BotTurnRunner botTurnRunner) {
        botTurnRunner.stop();
        try {
            String rules = """
                    A játékosok felváltva - a golyóikból egyet-egyet a táblára téve - piramist építenek, versenyezve, hogy melyikük rakja fel az utolsó golyót a csúcsra. (Pontosabban: amelyik játékosnak az építkezés befejezése előtt elfogynak a golyói, az elvesztette a játékot. Még pontosabban: Lépéskényszer van! Aki nem tud lépni vesztett.)


                    A lerakás közben a játékosok két szabály alapján spórolhatnak golyóikkal:

                    1. Lépésnek számít egy korábban táblára helyezett golyó magasabb szintre (egy már kialakult négyes tetejére) való áthelyezése. Ez akkor tehető meg, ha a választott golyó más golyókat nem támaszt alá, tehát bontani tilos!
                    2. Ha pedig bármely szinten (négyzet alakban) egymás mellé sikerül tenni négy saját golyót, akkor a korábban felrakott saját golyók közül legfeljebb 2 db levehető: akár az éppen letett golyó is, de olyan nem, amely bontást okoz.


                    Megjegyzések, szabálymagyarázatok:

                    1. Vegyük észre, hogy az utóbbi szabály megeengedő jellegű! Ha a játékos úgy ítéli meg, hogy kedvezőbb számára a sikeres folytatáshoz, akkor 1 db-ot is levehet, sőt: el is állhat a levétel jogától.
                    2. Előfordulhat, hogy egy lépésben két négyes is kialakulhat. Ekkor is csak max. 2 db saját golyó vehető le.
                    3. Két golyó levételekor a fokozatos bontás megengedett, azaz egy alátámasztott golyó és annak alátámasztója - ebben a sorrendben - levehető, feltéve hogy az alátámasztó felett más golyó már nincsen, amit alátámasztana.
                    """;

            JTextArea textArea = new JTextArea(rules);
            textArea.setEditable(false);
            textArea.setLineWrap(true);
            textArea.setWrapStyleWord(true);

            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new Dimension(600, 450));

            JOptionPane.showMessageDialog(this, scrollPane, "Játékszabályok", JOptionPane.PLAIN_MESSAGE);
        } finally {
            botTurnRunner.startIfNeeded();
        }
    }
}