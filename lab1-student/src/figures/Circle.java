package figures;

import geometry.Point2;
import rendering.DrawingContext;

/** STUDENTUPPGIFT: en cirkel med centrum och positiv, ändlig radie. */
public final class Circle implements Figure {
  private double radius;
  private Point2 center;

  /** Skapar cirkeln. Null och ogiltig radie ska avvisas. */
  public Circle(Point2 center, double radius) {
  // TODO: etablera ett giltigt tillstånd.
    this.radius = radius;
    this.center = center;
  }

  @Override
  public void draw(DrawingContext context) {
    context.circle(center, radius);
  }

  @Override
  public Point2 getCenter() {
    return center;
  }
}
