package figures;
import geometry.Point2;
import rendering.DrawingContext;
import java.util.List;

/** Sammansättning i världskoordinater. Strukturen är fast efter konstruktion;
 * barnens geometri kan ändras. Inga add/remove-metoder på Figure.
 */
public final class CompositeFigure implements Figure
  {
  private final List<Figure> parts;

  public CompositeFigure(List<Figure> parts)
    {
    this.parts = List.copyOf(parts);
    }

  @Override
  public List<Figure> parts()
    {
    return parts;
    }

  @Override
  public void draw(DrawingContext context)
    {
    throw new UnsupportedOperationException("LABB3: implementera Composite.draw.");
    }

  @Override
  public void move(double dx, double dy)
    {
    throw new UnsupportedOperationException("LABB3: implementera Composite.move.");
    }

  @Override
  public Point2 getCenter()
    {
    throw new UnsupportedOperationException("LABB3: implementera gruppens getCenter.");
    }

  @Override
  public void rotate(double radians)
    {
    throw new UnsupportedOperationException("LABB3: implementera gruppens rotation kring eget centrum.");
    }

  @Override
  public void rotate(double radians, Point2 pivot)
    {
    throw new UnsupportedOperationException("LABB3: implementera gemensam pivot och delegation.");
    }
  }
