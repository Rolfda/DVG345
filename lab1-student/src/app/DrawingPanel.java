package app;

import figures.Figure;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.List;
import javax.swing.JPanel;

/** Infrastruktur: visar listan genom Figure-kontraktet, utan typkontroller. */
public final class DrawingPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private final List<Figure> figures;

    public DrawingPanel(List<Figure> figures) {
        this.figures = List.copyOf(figures);
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(720, 480));
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D copy = (Graphics2D) graphics.create();
        try {
            copy.setColor(Color.BLACK);
            copy.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            var context = new AwtDrawingContext(copy);
            for (Figure figure : figures)
                figure.draw(context);
        } finally {
            copy.dispose();
        }
    }
}
