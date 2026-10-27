package figures;

import geometry.Point2;
import rendering.DrawingContext;

/** Ersätt denna platshållare med din egen Square från labb 1.
 * Lägg sedan till move enligt Figure-kontraktet. Se Line för ett färdigt exempel.
 */
public final class Square implements Figure
  {
  public Square(Point2 topLeft, double side)
    {
    throw new UnsupportedOperationException("LABB2: kopiera din egen Square från labb 1.");
    }

  @Override
  public void draw(DrawingContext context)
    {
    throw new UnsupportedOperationException("LABB2: kopiera din egen Square.draw från labb 1.");
    }

  @Override
  public void move(double dx, double dy)
    {
    throw new UnsupportedOperationException("LABB2: implementera Square.move.");
    }

  @Override
  public Point2 getCenter()
    {
    throw new UnsupportedOperationException("LABB: implementera getCenter från geometrin.");
    }
  }
