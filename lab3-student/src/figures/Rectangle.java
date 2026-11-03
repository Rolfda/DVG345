package figures;

import java.util.Objects;

import geometry.Point2;
import rendering.DrawingContext;

/**
 * STUDENTUPPGIFT: axelparallell rektangel, beskriven av övre vänstra hörnet,
 * bredd och höjd. Båda måtten ska vara positiva och ändliga.
 */
public final class Rectangle implements Figure {
	private Point2 A;
	private Point2 B;
	private Point2 C;
	private Point2 D;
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
		this.A = topLeft;
		C = new Point2(topLeft.x(), topLeft.y() + height);
		B = new Point2(topLeft.x() + width, topLeft.y());
		D = new Point2(C.x() + width, B.y() + height);
	}

	@Override
	public void draw(DrawingContext context) {
		context.line(A, B);
		context.line(A, C);
		context.line(B, D);
		context.line(C, D);
	}

	@Override
	public Point2 getCenter() {
		return A.midpoint(D);
	}

	@Override
	public void move(double dx, double dy) {
	Point2 nextA = A.translated(dx, dy);
	Point2 nextTopRight = B.translated(dx, dy);
	Point2 nextBottomLeft = C.translated(dx, dy);
	Point2 nextBottomRight = D.translated(dx, dy);

	A = nextA;
	B = nextTopRight;
	C = nextBottomLeft;
	D = nextBottomRight;
	}

	@Override 
	public void rotate(double radians){

	}
	
	@Override 
	public void rotate(double radians, Point2 pivot){

	}
}