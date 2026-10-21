package figures;

import geometry.Point2;
import rendering.DrawingContext;

/** STUDENTUPPGIFT: en cirkel med centrum och positiv, ändlig radie. */
public final class Circle implements Figure
  {
  // TODO: välj instansvariabler som beskriver cirkelns geometri.

  /** Skapar cirkeln. Null och ogiltig radie ska avvisas. */
  public Circle(Point2 center, double radius)
    {
    // TODO: etablera ett giltigt tillstånd.
    throw new UnsupportedOperationException("Implementera Circle-konstruktorn.");
    }

  @Override
  public void draw(DrawingContext context)
    {
    // TODO: använd ritporten utan att ändra geometrin.
    throw new UnsupportedOperationException("Implementera Circle.draw.");
    }

  @Override
  public Point2 getCenter()
    {
    throw new UnsupportedOperationException("LABB: implementera getCenter från geometrin.");
    }
  }
