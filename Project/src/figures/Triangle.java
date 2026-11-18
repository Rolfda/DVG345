package figures;

import java.util.Arrays;
import java.util.Objects;
import java.awt.*;
import geometry.Point2;
import rendering.DrawingContext;

public class Triangle implements Figure {
	private Point2[] vertices;
	private float lineWeight;
	private Color colour;

	public Triangle(Point2 A, Point2 B, Point2 C) {
		this(A, B, C, 1f);
	}

	public Triangle(Point2 A, Point2 B, Point2 C, float lineWeight) {
		Objects.requireNonNull(A);
		Objects.requireNonNull(B);
		Objects.requireNonNull(C);
		
		if (lineWeight <= 0) throw new IllegalArgumentException("line weight");
		if (Math.abs(det(A, B, C)) < 0.000001) {
			throw new IllegalArgumentException();
		}

		vertices = new Point2[3];		
		vertices[0] = A;
		vertices[1] = B;
		vertices[2] = C;
		this.lineWeight = lineWeight;
		colour = Color.BLACK;
	}

	private double det(Point2 A, Point2 B, Point2 C) {
		return A.x() * (B.y()-C.y()) - B.x() * (A.x()-C.x()) + C.x() * (A.y()-B.y());
	}

	@Override
	public void draw(DrawingContext context) {
		context.polygon(Arrays.asList(vertices), lineWeight, colour);
	}

	@Override
	public Point2 getCenter() {
		double x = vertices[0].x() / 3 + vertices[1].x() / 3 + vertices[2].x() / 3;
		double y = vertices[0].y() / 3 + vertices[1].y() / 3 + vertices[2].y() / 3;

		return new Point2(x, y);
	}

	@Override 
	public void move(double dx, double dy) {
		Point2[] next = new Point2[3];

		for (int i = 0; i < next.length; i++) {
			next[i] = vertices[i].translated(dx, dy);
		}
		for (int i = 0; i < next.length; i++) {
			vertices[i] = next[i];
		}
	}

	@Override 
	public void rotate(double radians){
		rotate(radians, getCenter());
	}
	
	@Override 
	public void rotate(double radians, Point2 pivot){
		Point2[] next = new Point2[3];

		for (int i = 0; i < next.length; i++) {
			next[i] = vertices[i].rotated(radians, pivot);
		}
		for (int i = 0; i < next.length; i++) {
			vertices[i] = next[i];
		}
	}
}
