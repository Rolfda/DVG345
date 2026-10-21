package figures;

import geometry.Point2;
import rendering.DrawingContext;

/** STUDENTUPPGIFT: axelparallell rektangel, beskriven av övre vänstra hörnet,
 * bredd och höjd. Båda måtten ska vara positiva och ändliga.
 */
public final class Rectangle implements Figure
  {
  // TODO: välj instansvariabler.

  /** Skapar rektangeln. Även de beräknade hörnen måste vara ändliga. */
  public Rectangle(Point2 topLeft, double width, double height)
    {
    throw new UnsupportedOperationException("Implementera Rectangle-konstruktorn.");
    }

  @Override
  public void draw(DrawingContext context)
    {
    // TODO: bygg konturen med ritportens line-operation.
    throw new UnsupportedOperationException("Implementera Rectangle.draw.");
    }

  @Override
  public Point2 getCenter()
    {
    throw new UnsupportedOperationException("LABB: implementera getCenter från geometrin.");
    }
  }
