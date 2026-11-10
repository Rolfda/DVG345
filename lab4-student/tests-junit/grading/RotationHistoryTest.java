package grading;
import figures.*;
import geometry.Point2;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Timeout;
import static org.junit.jupiter.api.Assertions.*;

@Timeout(5)
public class RotationHistoryTest
  {
  @Test @DisplayName("RotateCommand har privata instansfält")
  void privateFields() { Support.assertPrivateInstanceFields(commands.RotateCommand.class); }

  @Test @DisplayName("Rotation kan utföras, ångras och göras om med samma pivot och identitet")
  void undoRedo()
    {
    Figure f=new Line(new Point2(2,0),new Point2(4,0));
    var doc=new model.DrawingDocument(List.of(f));
    var history=new commands.History();
    history.execute(new commands.RotateCommand(doc,f,Math.PI/2,new Point2(0,0)));
    Support.assertDrawing(f,List.of(new Support.Stroke(new Point2(0,2),new Point2(0,4))));
    history.undo();
    Support.assertDrawing(f,List.of(new Support.Stroke(new Point2(2,0),new Point2(4,0))));
    history.redo();
    Support.assertDrawing(f,List.of(new Support.Stroke(new Point2(0,2),new Point2(0,4))));
    assertSame(f,doc.figures().get(0));
    }

  @Test @DisplayName("Standardkommandot roterar en grupp kring dess fångade centrum")
  void groupOwnPivot()
    {
    Figure a=new Circle(new Point2(0,0),1),b=new Circle(new Point2(10,0),1);
    Figure group=new CompositeFigure(List.of(a,new CompositeFigure(List.of(b))));
    var doc=new model.DrawingDocument(List.of(group));
    var history=new commands.History();
    history.execute(new commands.RotateCommand(doc,group,Math.PI/2));
    Support.assertDrawing(a,List.of(new Support.Ring(new Point2(5,-5),1)));
    Support.assertDrawing(b,List.of(new Support.Ring(new Point2(5,5),1)));
    history.undo();
    Support.assertDrawing(a,List.of(new Support.Ring(new Point2(0,0),1)));
    Support.assertDrawing(b,List.of(new Support.Ring(new Point2(10,0),1)));
    assertSame(group,doc.figures().get(0));
    }

  @Test @DisplayName("Blandad flyttning och rotation återställs i omvänd ordning; ny handling rensar redo")
  void mixedHistory()
    {
    Figure f=new Line(new Point2(2,0),new Point2(4,0));
    var doc=new model.DrawingDocument(List.of(f));
    var history=new commands.History();
    history.execute(new commands.MoveCommand(doc,f,10,0));
    history.execute(new commands.RotateCommand(doc,f,Math.PI/2,new Point2(0,0)));
    history.undo();history.undo();
    Support.assertDrawing(f,List.of(new Support.Stroke(new Point2(2,0),new Point2(4,0))));
    history.redo();history.redo();
    Support.assertDrawing(f,List.of(new Support.Stroke(new Point2(0,12),new Point2(0,14))));
    history.undo();
    history.execute(new commands.RotateCommand(doc,f,-Math.PI/2,new Point2(0,0)));
    assertEquals(0,history.redoCount());
    }

  @Test @DisplayName("Misslyckad grupprotation lämnar modell, notifieringar och redo orörda")
  void failedRotation()
    {
    Figure a=new Circle(new Point2(1,2),3);
    Figure b=new Line(new Point2(Double.MAX_VALUE,Double.MAX_VALUE),new Point2(0,0));
    Figure f=new CompositeFigure(List.of(a,b));
    var doc=new model.DrawingDocument(List.of(f));
    var history=new commands.History();
    history.execute(new commands.RotateCommand(doc,a,0.2));history.undo();
    var before=Support.drawing(f);
    int[] notifications={0};doc.addListener(()->notifications[0]++);
    assertThrows(IllegalArgumentException.class,()->history.execute(
        new commands.RotateCommand(doc,f,Math.PI/4,new Point2(0,0))));
    Support.assertDrawing(f,before);
    assertEquals(0,history.undoCount());assertEquals(1,history.redoCount());
    assertEquals(0,notifications[0]);
    }
  }
