package grading;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Timeout;
import static org.junit.jupiter.api.Assertions.*;
import figures.*;
import geometry.Point2;
import java.util.List;
import java.awt.Color;

@Timeout(5)
public class HistoryTest
  {
  @Test @DisplayName("Flyttkommando: instansfälten är privata, även i basklasser")
  void commandFieldsArePrivate()
    {
    Support.assertPrivateInstanceFields(commands.MoveCommand.class);
    }

  @Test @DisplayName("Avvisad flyttning bevarar figur, dokument och befintlig redo")
  void failedMovePreservesState()
    {
    Figure figure = new Line(new Point2(0, 0), new Point2(Double.MAX_VALUE, 1));
    var document = new model.DrawingDocument(List.of(figure));
    var history = new commands.History();
    history.execute(new commands.MoveCommand(document, figure, 0, 1));
    history.undo();
    var before = Support.drawing(figure);
    assertThrows(IllegalArgumentException.class, () ->
        history.execute(new commands.MoveCommand(document, figure, Double.MAX_VALUE, 0)));
    Support.assertDrawing(figure, before);
    assertSame(figure, document.figures().get(0));
    assertEquals(0, history.undoCount());
    assertEquals(1, history.redoCount());
    history.redo();
    assertEquals(1, history.undoCount());
    assertEquals(0, history.redoCount());
    Support.assertDrawing(figure, List.of(
        new Support.Stroke(new Point2(0, 1), new Point2(Double.MAX_VALUE, 2))));
    }

  @Test @DisplayName("Flyttkommando: execute, undo och redo")
  void moveUndoRedo()
    {
    Figure figure = new Circle(new Point2(10, 20), 5);
    var document = new model.DrawingDocument(List.of(figure));
    var history = new commands.History();
    history.execute(new commands.MoveCommand(document, figure, 0.3, -0.7));
    Support.assertDrawing(figure, List.of(new Support.Ring(new Point2(10.3, 19.3), 5)));
    history.undo();
    Support.assertDrawing(figure, List.of(new Support.Ring(new Point2(10, 20), 5)));
    history.redo();
    Support.assertDrawing(figure, List.of(new Support.Ring(new Point2(10.3, 19.3), 5)));
    assertSame(figure, document.figures().get(0));
    }

  @Test @DisplayName("Ny ändring efter undo rensar redo")
  void redoBranch()
    {
    Figure figure = new Circle(new Point2(10, 20), 5);
    var document = new model.DrawingDocument(List.of(figure));
    var history = new commands.History();
    history.execute(new commands.MoveCommand(document, figure, 1, 2));
    history.undo();
    assertEquals(1, history.redoCount());
    history.execute(new commands.MoveCommand(document, figure, 3, 4));
    assertEquals(0, history.redoCount());
    }

  @Test @DisplayName("En dragning ger ett kommando utan dubbel flyttning")
  void gesture()
    {
    Figure figure = new Circle(new Point2(10, 20), 5);
    var document = new model.DrawingDocument(List.of(figure));
    var history = new commands.History();
    var tool = new tools.MoveTool(document, new model.Selection(), history);
    tool.pressed(new Point2(10, 20), false);
    tool.dragged(new Point2(20, 25));
    tool.dragged(new Point2(30, 30));
    assertEquals(0, history.undoCount());
    Support.assertDrawing(figure, List.of(new Support.Ring(new Point2(10, 20), 5)));
    tool.released(new Point2(30, 30));
    assertEquals(1, history.undoCount());
    Support.assertDrawing(figure, List.of(new Support.Ring(new Point2(30, 30), 5)));
    }

  @Test @DisplayName("Avbruten flyttgest ändrar varken dokument eller historik")
  void cancelGesture()
    {
    Figure figure = new Circle(new Point2(10, 20), 5);
    var document = new model.DrawingDocument(List.of(figure));
    var history = new commands.History();
    var tool = new tools.MoveTool(document, new model.Selection(), history);
    tool.pressed(new Point2(10, 20), false);
    tool.dragged(new Point2(30, 30));
    tool.cancel();
    tool.released(new Point2(30, 30));
    assertEquals(0, history.undoCount());
    Support.assertDrawing(figure, List.of(new Support.Ring(new Point2(10, 20), 5)));
    }

  @Test @DisplayName("Avvisat kommando vid musupp avslutar flyttgesten och bevarar redo")
  void rejectedReleaseEndsGesture()
    {
    Figure figure = new Line(new Point2(0, 0), new Point2(Double.MAX_VALUE, 0));
    var document = new model.DrawingDocument(List.of(figure));
    var history = new commands.History();
    history.execute(new commands.MoveCommand(document, figure, 0, 1));
    history.undo();
    var before = Support.drawing(figure);
    int[] changes = { 0 };
    document.addListener(() -> changes[0]++);
    var tool = new tools.MoveTool(document, new model.Selection(), history);
    tool.pressed(new Point2(0, 0), false);

    assertThrows(IllegalArgumentException.class,
        () -> tool.released(new Point2(Double.MAX_VALUE, 0)));
    tool.drawPreview(new rendering.DrawingContext()
      {
      public void line(Point2 a, Point2 b, float lineWidth, Color colour) { fail("Avslutad gest ska inte ha preview."); }
      public void circle(Point2 center, double radius, float lineWidth, Color colour) { fail("Avslutad gest ska inte ha preview."); }
      public void polygon(List<Point2> vertices, float lineWidth, Color colour) { fail("Avslutad gest ska inte ha preview."); }
      });
    // Ett andra musupp får inte återanvända den avslutade gestens mål.
    tool.released(new Point2(1, 0));
    Support.assertDrawing(figure, before);
    assertSame(figure, document.figures().get(0));
    assertEquals(0, history.undoCount());
    assertEquals(1, history.redoCount());
    assertEquals(0, changes[0]);
    }

  }
