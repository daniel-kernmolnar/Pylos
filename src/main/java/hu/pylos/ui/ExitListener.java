package hu.pylos.ui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ExitListener implements ActionListener {
    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        System.exit(0);
    }
}