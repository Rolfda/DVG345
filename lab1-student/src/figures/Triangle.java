package figures;

import geometry.Point2;
import rendering.DrawingContext;
import java.util.Objects;

public class Triangle implements Figure {
	private Point2[] vertices;

	public Triangle(Point2 A, Point2 B, Point2 C) {
		Objects.requireNonNull(A);
		Objects.requireNonNull(B);
		Objects.requireNonNull(C);

		if (Math.abs(det(A, B, C)) < 0.000001) {
			throw new IllegalArgumentException();
		}
		
		vertices = new Point2[3];
		vertices[0] = A;
		vertices[1] = B;
		vertices[2] = C;
	}

	private double det(Point2 A, Point2 B, Point2 C) {
		return A.x() * (B.y()-C.y()) - B.x() * (A.x()-C.x()) + C.x() * (A.y()-B.y());	
	}

	@Override
	public void draw(DrawingContext context) {
		context.line(vertices[0], vertices[1]);
		context.line(vertices[1], vertices[2]);
		context.line(vertices[2], vertices[0]);
	}

	@Override
	public Point2 getCenter() {
		double x = (vertices[0].x() + vertices[1].x() + vertices[2].x()) / 3;
		double y = (vertices[0].y() + vertices[1].y() + vertices[2].y()) / 3;

		return new Point2(x, y);
	}
}
