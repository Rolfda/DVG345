package figures;

import geometry.Point2;
import rendering.DrawingContext;

/** Ersätt denna platshållare med din egen Circle från labb 1.
 * Lägg sedan till move enligt Figure-kontraktet. Se Line för ett färdigt exempel.
 */
public final class Circle implements Figure
  {
  public Circle(Point2 center, double radius)
    {
    throw new UnsupportedOperationException("LABB2: kopiera din egen Circle från labb 1.");
    }

  @Override
  public void draw(DrawingContext context)
    {
    throw new UnsupportedOperationException("LABB2: kopiera din egen Circle.draw från labb 1.");
    }

  @Override
  public void move(double dx, double dy)
    {
    throw new UnsupportedOperationException("LABB2: implementera Circle.move.");
    }

  @Override
  public Point2 getCenter()
    {
    throw new UnsupportedOperationException("LABB: implementera getCenter från geometrin.");
    }
  }
