package figures;

import java.util.Arrays;
import java.util.Objects;
import java.awt.*;
import geometry.Point2;
import rendering.DrawingContext;

/**
 * STUDENTUPPGIFT: axelparallell rektangel, beskriven av övre vänstra hörnet,
 * bredd och höjd. Båda måtten ska vara positiva och ändliga.
 */
public final class Rectangle implements Figure {
	private Point2[] vertices;
	private float lineWeight;
	private Color colour;

	/** Skapar rektangeln. Även de beräknade hörnen måste vara ändliga. */
	public Rectangle(Point2 topLeft, double width, double height) {
		this(topLeft, width, height, 1f);
	}

	public Rectangle(Point2 topLeft, double width, double height, float lineWeight) {
		Objects.requireNonNull(topLeft);

		if (width <= 0 || height <= 0 || !Double.isFinite(topLeft.x() + width) || !Double.isFinite(topLeft.y() + height)
				|| lineWeight <= 0) {
			throw new IllegalArgumentException();
		}

		vertices = new Point2[4];
		vertices[0] = topLeft;
		vertices[1] = new Point2(topLeft.x() + width, topLeft.y());
		vertices[3] = new Point2(topLeft.x(), topLeft.y() + height);
		vertices[2] = new Point2(vertices[3].x() + width, vertices[1].y() + height);
		this.lineWeight = lineWeight;
		colour = Color.BLACK;
	}

	public Rectangle(Point2[] vertices) {
		Objects.requireNonNull(vertices);

		for (Point2 point2 : vertices) {
			Objects.requireNonNull(point2);
		}
		if (!(vertices.length == 4) || vertices[0].x() == vertices[1].x() || vertices[0].y() == vertices[3].y()) {
			throw new IllegalArgumentException();
		}

		this.vertices = new Point2[4];
		lineWeight = 1f;
		for (int i = 0; i < vertices.length; i++) {
			this.vertices[i] = vertices[i];
		}

	}

	@Override
	public void draw(DrawingContext context) {
		context.polygon(Arrays.asList(vertices), lineWeight, colour);
	}

	@Override
	public Point2 getCenter() {
		return vertices[0].midpoint(vertices[2]);
	}

	@Override
	public void move(double dx, double dy) {
		Point2[] next = new Point2[4];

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
		Point2[] next = new Point2[4];

		for (int i = 0; i < next.length; i++) {
			next[i] = vertices[i].rotated(radians, pivot);
		}
		for (int i = 0; i < next.length; i++) {
			vertices[i] = next[i];
		}
	}
}