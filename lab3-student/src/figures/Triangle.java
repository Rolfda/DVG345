package figures;

import geometry.Point2;
import rendering.DrawingContext;
import java.util.Objects;

public class Triangle implements Figure {
	private Point2[] vertices;
	private Point2 A;
	private Point2 B;
	private Point2 C;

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
			
		this.A = A;
		this.B = B;
		this.C = C;
	}

	private double det(Point2 A, Point2 B, Point2 C) {
		return A.x() * (B.y()-C.y()) - B.x() * (A.x()-C.x()) + C.x() * (A.y()-B.y());	
	}

	@Override
	public void draw(DrawingContext context) {
		context.line(A, B);
		context.line(B, C);
		context.line(C, A);
	}

	@Override
	public Point2 getCenter() {
		double x = (A.x() + B.x() + C.x()) / 3;
		double y = (A.y() + B.y() + C.y()) / 3;

		return new Point2(x, y);
	}

	@Override 
	public void move(double dx, double dy) {
		Point2 newA = A.translated(dx, dy);
		Point2 newB = B.translated(dx, dy);
		Point2 newC = C.translated(dx, dy);

		A = newA;
		B = newB;
		C = newC;
	}


	@Override 
	public void rotate(double radians){

	}
	
	@Override 
	public void rotate(double radians, Point2 pivot){

	}
}
