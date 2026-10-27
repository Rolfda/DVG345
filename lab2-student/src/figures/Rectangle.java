package figures;

import java.util.Objects;

import geometry.Point2;
import rendering.DrawingContext;

/**
 * STUDENTUPPGIFT: axelparallell rektangel, beskriven av övre vänstra hörnet,
 * bredd och höjd. Båda måtten ska vara positiva och ändliga.
 */
public final class Rectangle implements Figure {
	private Point2 topLeft;
	private Point2 topRight;
	private Point2 bottomLeft;
	private Point2 bottomRight;
    //private double width;
    //private double height;

	/** Skapar rektangeln. Även de beräknade hörnen måste vara ändliga. */
	public Rectangle(Point2 topLeft, double width, double height) {
		Objects.requireNonNull(topLeft);

		if (width <= 0 || height <= 0 || !Double.isFinite(topLeft.x() + width) ||
			!Double.isFinite(topLeft.y() + height)) {
			throw new IllegalArgumentException();
		}

		//this.width = width;
		//this.height = height;
		this.topLeft = topLeft;
		bottomLeft = new Point2(topLeft.x(), topLeft.y() + height);
		topRight = new Point2(topLeft.x() + width, topLeft.y());
		bottomRight = new Point2(bottomLeft.x() + width, topRight.y() + height);
	}

	@Override
	public void draw(DrawingContext context) {
		context.line(topLeft, topRight);
		context.line(topLeft, bottomLeft);
		context.line(topRight, bottomRight);
		context.line(bottomLeft, bottomRight);
	}

	@Override
	public Point2 getCenter() {
		return topLeft.midpoint(bottomRight);
	}

	@Override
	public void move(double dx, double dy) {
	Point2 nextTopLeft = topLeft.translated(dx, dy);
	Point2 nextTopRight = topRight.translated(dx, dy);
	Point2 nextBottomLeft = bottomLeft.translated(dx, dy);
	Point2 nextBottomRight = bottomRight.translated(dx, dy);

	topLeft = nextTopLeft;
	topRight = nextTopRight;
	bottomLeft = nextBottomLeft;
	bottomRight = nextBottomRight;
	}
}