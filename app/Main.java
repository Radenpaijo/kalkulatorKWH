package app;

import javax.swing.SwingUtilities;
import ui.MainFrame;

/**
 * Entry point for the application.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame f = new MainFrame();
            f.setVisible(true);
        });
    }
}
