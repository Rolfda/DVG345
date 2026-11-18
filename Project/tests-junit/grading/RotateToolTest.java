package grading;
import figures.*;
import geometry.Point2;
import model.DrawingDocument;
import model.Selection;
import tools.RotateTool;
import commands.History;
import rendering.DrawingContext;
import java.util.List;
import java.util.ArrayList;
import java.awt.Color;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

public class RotateToolTest
  {
  @Test @DisplayName("Rotationsverktyg labb 4: preview ändrar inte modellen, hela gesten blir ett ångrbart kommando")
  void oneCommandForNestedGroup()
    {
    var a = new Circle(new Point2(10,20),2);
    var b = new Circle(new Point2(30,20),2);
    var group = new CompositeFigure(List.of(a,new CompositeFigure(List.of(b))));
    var doc = new DrawingDocument(List.of(group));
    var selection = new Selection(); selection.toggle(group);
    var history = new History();
    int[] changed={0}; doc.addListener(()->changed[0]++);
    var tool = new RotateTool(doc,selection,history);
    tool.pressed(new Point2(100,20),false);
    tool.dragged(new Point2(100,100)); tool.dragged(new Point2(20,100));
    assertEquals(new Point2(10,20),a.getCenter()); assertEquals(0,history.undoCount());
    var rings = new ArrayList<Point2>();
    tool.drawPreview(new DrawingContext()
      {
      public void line(Point2 x,Point2 y, float lineWidth, Color colour) { }
      public void polygon(List<Point2> points, float lineWidth, Color colour) { fail("Gruppen innehåller bara cirklar."); }
      public void circle(Point2 center,double radius, float lineWidth, Color colour) { rings.add(center); }
      });
    assertEquals(2,rings.size());
    assertEquals(20,rings.get(0).x(),1e-8); assertEquals(10,rings.get(0).y(),1e-8);
    assertEquals(20,rings.get(1).x(),1e-8); assertEquals(30,rings.get(1).y(),1e-8);
    assertEquals(0,changed[0]);
    tool.released(new Point2(20,100));
    assertEquals(1,history.undoCount()); assertEquals(1,changed[0]);
    Support.assertDrawing(a,List.of(new Support.Ring(new Point2(20,10),2)));
    Support.assertDrawing(b,List.of(new Support.Ring(new Point2(20,30),2)));
    history.undo();
    Support.assertDrawing(a,List.of(new Support.Ring(new Point2(10,20),2)));
    Support.assertDrawing(b,List.of(new Support.Ring(new Point2(30,20),2)));
    history.redo();
    Support.assertDrawing(a,List.of(new Support.Ring(new Point2(20,10),2)));
    tool.dragged(new Point2(-100,20));
    assertEquals(1,history.undoCount());
    }

  @Test @DisplayName("Rotationsverktyg labb 4: polygonpreview roterar hörnen kring samma pivot utan modelländring")
  void polygonPreview()
    {
    var rectangle = new Rectangle(new Point2(10,20),20,10);
    var doc = new DrawingDocument(List.of(rectangle));
    var selection = new Selection(); selection.toggle(rectangle);
    var history = new History();
    var tool = new RotateTool(doc,selection,history);
    var before = Support.drawing(rectangle);
    tool.pressed(new Point2(100,25),false); tool.dragged(new Point2(20,100));
    var polygons = new ArrayList<List<Point2>>();
    tool.drawPreview(new DrawingContext()
      {
      public void line(Point2 a,Point2 b, float lineWidth, Color colour) { }
      public void circle(Point2 center,double radius, float lineWidth, Color colour) { fail("Fel ritoperation."); }
      public void polygon(List<Point2> points, float lineWidth, Color colour) { polygons.add(List.copyOf(points)); }
      });
    assertEquals(1,polygons.size()); assertEquals(4,polygons.get(0).size());
    for (Point2 p : polygons.get(0))
      {
      assertEquals(5,Math.abs(p.x()-20),1e-8);
      assertEquals(10,Math.abs(p.y()-25),1e-8);
      }
    tool.cancel(); Support.assertDrawing(rectangle,before);
    assertEquals(0,history.undoCount());
    }

  @Test @DisplayName("Rotationsverktyg labb 4: cancel och nollgest bevarar modell och befintlig redo")
  void cancelAndZero()
    {
    var line = new Line(new Point2(10,20),new Point2(30,20));
    var doc = new DrawingDocument(List.of(line));
    var selection = new Selection(); selection.toggle(line);
    var history = new History();
    history.execute(new commands.RotateCommand(doc,line,0.5)); history.undo();
    var before = Support.drawing(line);
    var tool = new RotateTool(doc,selection,history);
    tool.pressed(new Point2(100,20),false); tool.dragged(new Point2(20,100));
    tool.cancel(); tool.released(new Point2(20,100));
    assertEquals(0,history.undoCount()); assertEquals(1,history.redoCount());
    tool.pressed(new Point2(100,20),false); tool.released(new Point2(100,20));
    assertEquals(0,history.undoCount()); assertEquals(1,history.redoCount());
    Support.assertDrawing(line,before);
    }
  }
