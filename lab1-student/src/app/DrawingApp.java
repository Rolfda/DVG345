package app;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/** Startpunkt. Fönstret skapas på Swings händelsetråd. */
public final class DrawingApp {
    private DrawingApp() {
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("DVG345 – figurer, vecka 1");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new DrawingPanel(DemoContent.create()));
            frame.pack();
            frame.setLocationByPlatform(true);
            frame.setVisible(true);
        });
    }
}
