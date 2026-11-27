package figures;

import java.util.Arrays;
import java.util.Objects;
import java.awt.*;
import geometry.Point2;
import rendering.DrawingContext;
import style.FigureStyle;

/**
 * STUDENTUPPGIFT: axelparallell rektangel, beskriven av övre vänstra hörnet,
 * bredd och höjd. Båda måtten ska vara positiva och ändliga.
 */
public final class Rectangle implements Figure {
	private Point2[] vertices;
	private FigureStyle style;

	public record Data(Point2[] vertices, int rgb, float lineWeight) implements FigureData {
		@Override 
		public Rectangle toFigure() {
			return new Rectangle(this);
		}
	}

	public Rectangle(Data data) {
		this(data.vertices(), new FigureStyle(new Color(data.rgb()), data.lineWeight(), false));
	}

	/** Skapar rektangeln. Även de beräknade hörnen måste vara ändliga. */
	public Rectangle(Point2 topLeft, double width, double height) {
		this(topLeft, width, height, new FigureStyle(Color.BLACK, 1f, false));
	}

	public Rectangle(Point2 topLeft, double width, double height, FigureStyle style) {
		Objects.requireNonNull(topLeft);
		Objects.requireNonNull(style);

		if (width <= 0 || height <= 0 || !Double.isFinite(topLeft.x() + width)
				|| !Double.isFinite(topLeft.y() + height)) {
			throw new IllegalArgumentException();
		}

		vertices = new Point2[4];
		vertices[0] = topLeft;
		vertices[1] = new Point2(topLeft.x() + width, topLeft.y());
		vertices[3] = new Point2(topLeft.x(), topLeft.y() + height);
		vertices[2] = new Point2(vertices[3].x() + width, vertices[1].y() + height);
		this.style = style;
	}

	public Rectangle(Point2[] vertices, FigureStyle style) {
		Objects.requireNonNull(vertices);
		Objects.requireNonNull(style);

		for (Point2 point2 : vertices) {
			Objects.requireNonNull(point2);
		}
		if (!(vertices.length == 4) || vertices[0].x() == vertices[1].x() || vertices[0].y() == vertices[3].y() ||
				((vertices[0].x() - vertices[1].x() != vertices[3].x() - vertices[2].x()) || 
				(vertices[0].y() - vertices[3].y() != vertices[1].y() - vertices[2].y()))) {
				throw new IllegalArgumentException("invalid rectangle");
		}

		this.vertices = new Point2[4];
		for (int i = 0; i < vertices.length; i++) {
			this.vertices[i] = vertices[i];
		}
		this.style = style;
	}

	@Override 
	public Data toData() {
		return new Data(vertices, style.color().getRGB(), style.lineWeight());
	}

	@Override
	public void draw(DrawingContext context) {
		context.polygon(Arrays.asList(vertices), style);
	}

	@Override
	public Point2 getCenter() {
		return vertices[0].midpoint(vertices[2]);
	}

	@Override
	public void setStyle(FigureStyle style) {
		Objects.requireNonNull(style);
		this.style = style;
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

	@Override
	public void scale(double factor) {
		Point2 center = getCenter();
		Point2[] nextVertices = new Point2[vertices.length];
		for (int i = 0; i < vertices.length; i++) {
			nextVertices[i] = vertices[i].scaled(factor, center);
		}
		vertices = nextVertices;
	}
}