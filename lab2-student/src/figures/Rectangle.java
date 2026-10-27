package figures;

import geometry.Point2;
import rendering.DrawingContext;

/** Ersätt denna platshållare med din egen Rectangle från labb 1.
 * Lägg sedan till move enligt Figure-kontraktet. Se Line för ett färdigt exempel.
 */
public final class Rectangle implements Figure
  {
  public Rectangle(Point2 topLeft, double width, double height)
    {
    throw new UnsupportedOperationException("LABB2: kopiera din egen Rectangle från labb 1.");
    }

  @Override
  public void draw(DrawingContext context)
    {
    throw new UnsupportedOperationException("LABB2: kopiera din egen Rectangle.draw från labb 1.");
    }

  @Override
  public void move(double dx, double dy)
    {
    throw new UnsupportedOperationException("LABB2: implementera Rectangle.move.");
    }

  @Override
  public Point2 getCenter()
    {
    throw new UnsupportedOperationException("LABB: implementera getCenter från geometrin.");
    }
  }
