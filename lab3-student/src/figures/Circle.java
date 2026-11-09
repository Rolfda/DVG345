package figures;

import geometry.Point2;
import rendering.DrawingContext;
import java.util.Objects;

/** STUDENTUPPGIFT: en cirkel med centrum och positiv, ändlig radie. */
public final class Circle implements Figure {
	private double radius;
	private Point2 center;

	/** Skapar cirkeln. Null och ogiltig radie ska avvisas. */
	public Circle(Point2 center, double radius) {
		Objects.requireNonNull(center);

		if (!Double.isFinite(radius) || radius <= 0) {
			throw new IllegalArgumentException("Radie måste vara positiv och ändlig.");
		}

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
	
	@Override
	public void move(double dx, double dy) {
		Point2 nextCenter = center.translated(dx, dy);
		center = nextCenter;
	}

	@Override 
	public void rotate(double radians){
		rotate(radians, center);
	}
	
	@Override 
	public void rotate(double radians, Point2 pivot){
		//Objects.requireNonNull(pivot);
		//if(!Double.isFinite(radians)) throw new IllegalArgumentException();
		
		Point2 nextCenter = center.rotated(radians, pivot);
		center = nextCenter;
	}
}

