package hu.pylos.ui;

import hu.pylos.model.Game;

import java.awt.*;
import javax.swing.*;

public class GameFrame extends JFrame {
    public GameFrame(Game game) {
        super("Pylos");

        this.initializeGameFrame();

        this.createMenuBar();

        BoardPanel boardPanel = new BoardPanel(game.board());
        boardPanel.addMouseListener(new BoardPanelPressListener(game, boardPanel));
        this.add(boardPanel);

        StatusLabel statusLabel = new StatusLabel();
        statusLabel.update(game);
        boardPanel.addMouseListener(new StatusLabelListener(game, statusLabel));

        FinishRemoveButton finishRemovalButton = new FinishRemoveButton();
        finishRemovalButton.addActionListener(new FinishRemoveListener(game, statusLabel));

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(statusLabel, BorderLayout.CENTER);
        bottomPanel.add(finishRemovalButton, BorderLayout.EAST);
        this.add(bottomPanel, BorderLayout.SOUTH);

        this.setVisible(true);
    }

    private void initializeGameFrame() {
        this.setSize(800, 600);

        this.setResizable(true);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = createFileMenu();
        JMenu gameMenu = createGameMenu();
        JMenu helpMenu = createHelpMenu();

        menuBar.add(fileMenu);
        menuBar.add(gameMenu);
        menuBar.add(helpMenu);

        this.setJMenuBar(menuBar);
    }

    private JMenu createFileMenu() {
        JMenu fileMenu = new JMenu("Fájl");

        fileMenu.add(new JMenuItem("Mentés"));
        fileMenu.add(new JMenuItem("Betöltés"));

        return fileMenu;
    }

    private JMenu createGameMenu() {
        JMenu gameMenu = new JMenu("Játék");

        gameMenu.add(new JMenuItem("Undo"));
        gameMenu.add(new JMenuItem("Új játék"));
        gameMenu.add(new JMenuItem("Toplista"));
        gameMenu.add (new JMenuItem("Előzmények"));

        JMenuItem exitMenuItem = new JMenuItem("Kilépés");
        exitMenuItem.addActionListener(new ExitListener());
        gameMenu.add(exitMenuItem);

        return gameMenu;
    }

    private JMenu createHelpMenu() {
        JMenu helpMenu = new JMenu("Súgó");

        helpMenu.add(new JMenuItem("Játékszabályok"));

        return helpMenu;
    }
}