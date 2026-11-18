package grading;
import figures.Rectangle;
import geometry.Point2;
import rendering.DrawingContext;
import java.util.List;
import java.util.ArrayList;
import java.awt.Color;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
public class PolygonPreviewTest
  {
  @Test @DisplayName("Polygon: flyttverktygets preview förskjuter alla hörn utan modelländring")
  void preview()
    {
    var figure = new Rectangle(new Point2(20,20),40,30);
    var document = new model.DrawingDocument(List.of(figure));
    var selection = new model.Selection();
    var tool = new tools.MoveTool(document,selection,new commands.History());
    tool.pressed(new Point2(20,30),false);
    tool.dragged(new Point2(25,37));
    var polygons = new ArrayList<List<Point2>>();
    tool.drawPreview(new DrawingContext()
      {
      public void line(Point2 a,Point2 b,float lineWidth, Color colour) { fail("Preview ska bevara polygonoperationen."); }
      public void circle(Point2 c,double radius, float lineWidth, Color colour) { fail("Fel ritoperation."); }
      public void polygon(List<Point2> vertices, float lineWidth, Color colour) { polygons.add(List.copyOf(vertices)); }
      });
    assertEquals(1,polygons.size());
    assertEquals(java.util.Set.of(new Point2(25,27),new Point2(65,27),new Point2(65,57),new Point2(25,57)),
        new java.util.HashSet<>(polygons.get(0)));
    assertEquals(new Point2(40,35),figure.getCenter());
    tool.cancel();
    assertEquals(new Point2(40,35),figure.getCenter());
    }
  }
