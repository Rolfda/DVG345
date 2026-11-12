package grading;
import commands.GroupCommand;
import commands.History;
import figures.*;
import geometry.Point2;
import model.DrawingDocument;
import model.Selection;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Timeout;
import static org.junit.jupiter.api.Assertions.*;

@Timeout(5)
public class GroupCommandTest
  {
  private static Figure figure(double x) { return new Circle(new Point2(x, 0), 1); }
  private static void sameOrder(List<Figure> expected, List<Figure> actual)
    {
    assertEquals(expected.size(), actual.size(), "Antal figurer");
    for (int i = 0; i < expected.size(); i++)
      assertSame(expected.get(i), actual.get(i), "Figuridentitet på plats " + i);
    }

  @Test @DisplayName("Gruppkommando: privata instansfält")
  void privateFields() { Support.assertPrivateInstanceFields(GroupCommand.class); }

  @Test @DisplayName("Gruppering: redo återanvänder gruppen och återställer sparad markering och ordning")
  void groupUndoRedo()
    {
    Figure a = figure(0), b = figure(10), c = figure(20);
    DrawingDocument document = new DrawingDocument(List.of(a, b, c));
    Selection selection = new Selection();
    selection.toggle(c); selection.toggle(a);
    int[] changed = { 0 }; document.addListener(() -> changed[0]++);
    History history = new History();
    history.execute(new GroupCommand(document, selection, false));
    assertEquals(2, document.figures().size());
    Figure group = document.figures().get(1);
    sameOrder(List.of(b, group), document.figures());
    sameOrder(List.of(a, c), group.parts()); sameOrder(List.of(group), selection.figures());
    assertEquals(1, changed[0]);
    history.undo();
    sameOrder(List.of(a, b, c), document.figures());
    sameOrder(List.of(c, a), selection.figures()); assertEquals(2, changed[0]);
    // Markering är inte dokumentstruktur. Redo ska ändå använda det sparade eftertillståndet.
    selection.clear(); selection.toggle(b);
    history.redo();
    sameOrder(List.of(b, group), document.figures());
    sameOrder(List.of(a, c), group.parts()); sameOrder(List.of(group), selection.figures());
    assertEquals(3, changed[0]);
    history.undo(); history.redo();
    sameOrder(List.of(b, group), document.figures()); assertEquals(5, changed[0]);
    }

  @Test @DisplayName("Uppdelning: undo och redo bevarar direkta delar och nästlad grupp")
  void ungroupUndoRedo()
    {
    Figure x = figure(-10), a = figure(0), b = figure(10), c = figure(20), y = figure(30);
    Figure nested = new CompositeFigure(List.of(b, c));
    Figure group = new CompositeFigure(List.of(a, nested));
    DrawingDocument document = new DrawingDocument(List.of(x, group, y));
    Selection selection = new Selection(); selection.toggle(group);
    int[] changed = { 0 }; document.addListener(() -> changed[0]++);
    History history = new History();
    history.execute(new GroupCommand(document, selection, true));
    sameOrder(List.of(x, a, nested, y), document.figures());
    sameOrder(List.of(a, nested), selection.figures()); assertEquals(1, changed[0]);
    history.undo();
    sameOrder(List.of(x, group, y), document.figures());
    sameOrder(List.of(group), selection.figures()); assertEquals(2, changed[0]);
    history.redo();
    sameOrder(List.of(x, a, nested, y), document.figures());
    sameOrder(List.of(a, nested), selection.figures());
    sameOrder(List.of(a, nested), group.parts()); sameOrder(List.of(b, c), nested.parts());
    assertEquals(3, changed[0]);
    }
  }
