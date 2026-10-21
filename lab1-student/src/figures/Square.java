package figures;

import geometry.Point2;
import rendering.DrawingContext;

/** STUDENTUPPGIFT: axelparallell kvadrat med positiv, ändlig sidlängd. */
public final class Square implements Figure
  {
  // TODO: välj representation som bevarar fyra lika långa sidor.

  /** Skapar kvadraten. Null avvisas; även beräknade hörn ska vara ändliga. */
  public Square(Point2 topLeft, double side)
    {
    throw new UnsupportedOperationException("Implementera Square-konstruktorn.");
    }

  @Override
  public void draw(DrawingContext context)
    {
    // TODO: rita fyra sidor genom ritporten, utan att ändra geometrin.
    throw new UnsupportedOperationException("Implementera Square.draw.");
    }

  @Override
  public Point2 getCenter()
    {
    throw new UnsupportedOperationException("LABB: implementera getCenter från geometrin.");
    }
  }
