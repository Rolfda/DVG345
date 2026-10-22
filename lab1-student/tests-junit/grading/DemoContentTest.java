package grading;

import app.DemoContent;
import app.DrawingPanel;
import figures.Circle;
import figures.Figure;
import figures.Rectangle;
import figures.Square;
import java.awt.image.BufferedImage;
import javax.swing.SwingUtilities;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Timeout;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Labb 1: innehåll och integration, utan föreskrivna koordinater eller
 * ritordning.
 */
@Timeout(5)
public class DemoContentTest {
    private void assertContainsDrawable(Class<? extends Figure> type) {
        var figures = DemoContent.create();
        assertNotNull(figures, "DemoContent.create ska ge en figurlista");
        var matching = figures.stream().filter(type::isInstance).toList();
        assertFalse(matching.isEmpty(), "Lägg till minst en " + type.getSimpleName() + " i DemoContent");
        for (Figure figure : matching)
            assertFalse(Support.drawing(figure).isEmpty(),
                    type.getSimpleName() + " i DemoContent ska avge ritoperationer");
    }

    @Test
    @DisplayName("DemoContent: minst en cirkel finns och kan ritas")
    void containsCircle() {
        assertContainsDrawable(Circle.class);
    }

    @Test
    @DisplayName("DemoContent: minst en rektangel finns och kan ritas")
    void containsRectangle() {
        assertContainsDrawable(Rectangle.class);
    }

    @Test
    @DisplayName("DemoContent: minst en kvadrat finns och kan ritas")
    void containsSquare() {
        assertContainsDrawable(Square.class);
    }

    @Test
    @DisplayName("DemoContent: hela innehållet kan ritas genom Swing-ritytan")
    void panelPaintsDemoContent() throws Exception {
        var figures = DemoContent.create();
        assertNotNull(figures);
        assertFalse(figures.isEmpty(), "Exempelritningen får inte vara tom");
        for (Figure figure : figures) {
            assertNotNull(figure, "Figurlistan får inte innehålla null");
            assertFalse(Support.drawing(figure).isEmpty(), "Varje figur ska avge ritoperationer");
        }
        SwingUtilities.invokeAndWait(() -> {
            var panel = new DrawingPanel(figures);
            panel.setSize(720, 480);
            var image = new BufferedImage(720, 480, BufferedImage.TYPE_INT_RGB);
            var graphics = image.createGraphics();
            try {
                panel.paint(graphics);
            } finally {
                graphics.dispose();
            }
        });
    }
}
