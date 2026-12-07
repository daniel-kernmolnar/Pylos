package hu.pylos.ui;

import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RulesListener implements ActionListener {
    private static final String RULES = """
            A Pylos játékszabályai:

            1. A játék célja:
            A két játékos (világos és sötét) 15-15 golyóval egy 4 szintes (4x4, 3x3, 2x2, 1x1) piramist épít.
            Az nyer, aki a piramis csúcsára teszi az utolsó golyót, vagy akinek az ellenfele már nem tud szabályos lépést tenni.

            2. Lépések:
            - Új golyó lerakása: Egy üres, alátámasztott mezőre (barna kör vagy sárga körvonal) kattintva letehetsz egy golyót a készletedből.
            - Áthelyezés magasabb szintre: Kattints egy saját, szabadon álló golyóra (piros keret), majd egy 1 szinttel magasabb, üres, alátámasztott mezőre. Ilyenkor nem fogy a készleted. (A kijelölt golyó nem támaszthatja alá magát a célmezőt.)

            3. Négyzet és visszavétel:
            - Ha egy szinten 2x2-es, négy saját golyóból álló négyzetet alakítasz ki, legfeljebb 2 szabadon álló saját golyót visszavehetsz a készletedbe.
            - A visszavétel nem kötelező: a 'Visszavétel befejezése' gombbal 0 vagy 1 visszavétel után is lezárhatod a körödet.
            """;

    private final JFrame parent;
    private final BotTurnRunner botTurnRunner;

    public RulesListener(JFrame parent, BotTurnRunner botTurnRunner) {
        this.parent = parent;
        this.botTurnRunner = botTurnRunner;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.botTurnRunner.stop();

        try {
            JTextArea textArea = new JTextArea(RULES);
            textArea.setEditable(false);
            textArea.setLineWrap(true);
            textArea.setWrapStyleWord(true);

            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new Dimension(500, 300));

            JOptionPane.showMessageDialog(this.parent, scrollPane, "Játékszabályok", JOptionPane.INFORMATION_MESSAGE);
        } finally {
            this.botTurnRunner.startIfNeeded();
        }
    }
}