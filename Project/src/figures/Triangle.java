package figures;

import java.util.Arrays;
import java.util.Objects;
import java.awt.*;
import geometry.Point2;
import rendering.DrawingContext;
import style.FigureStyle;

public class Triangle implements Figure {
	private Point2[] vertices;
	private FigureStyle style;

	public record Data(Point2[] vertices, int rgb, float lineWeight) implements FigureData {
		@Override
		public Triangle toFigure() {
			return new Triangle(this);
		}
	}

	public Triangle(Data data) {
		this(data.vertices()[0], data.vertices()[1], data.vertices()[2],
		new FigureStyle(new Color(data.rgb()), data.lineWeight(), false));
	}

	public Triangle(Point2 A, Point2 B, Point2 C) {
		this(A, B, C, new FigureStyle(Color.BLACK, 1f, false));
	}

	public Triangle(Point2 A, Point2 B, Point2 C, FigureStyle style) {
		Objects.requireNonNull(style);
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
		this.style = style;
	}
	
	@Override 
	public Data toData() {
		return new Data(vertices, style.color().getRGB(), style.lineWeight());
	}
	
	private double det(Point2 A, Point2 B, Point2 C) {
		return A.x() * (B.y() - C.y()) - B.x() * (A.x() - C.x()) + C.x() * (A.y() - B.y());
	}

	@Override
	public void draw(DrawingContext context) {
		context.polygon(Arrays.asList(vertices), style);
	}

	@Override
	public Point2 getCenter() {
		double x = vertices[0].x() / 3 + vertices[1].x() / 3 + vertices[2].x() / 3;
		double y = vertices[0].y() / 3 + vertices[1].y() / 3 + vertices[2].y() / 3;

		return new Point2(x, y);
	}

	@Override
	public void setStyle(FigureStyle style) {
		Objects.requireNonNull(style);
		this.style = style;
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
	public void rotate(double radians) {
		rotate(radians, getCenter());
	}

	@Override
	public void rotate(double radians, Point2 pivot) {
		Point2[] next = new Point2[3];

		for (int i = 0; i < next.length; i++) {
			next[i] = vertices[i].rotated(radians, pivot);
		}
		for (int i = 0; i < next.length; i++) {
			vertices[i] = next[i];
		}
	}

	@Override
	public void scale(double factor) {
		Point2[] next = new Point2[3];
		for (int i = 0; i < next.length; i++) {
			next[i] = vertices[i].scaled(factor, getCenter());
		}
		vertices = next;
	}
}
