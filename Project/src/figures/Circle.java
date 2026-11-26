package figures;

import java.awt.*;
import geometry.Point2;
import rendering.DrawingContext;
import style.FigureStyle;

import java.util.Objects;

/** STUDENTUPPGIFT: en cirkel med centrum och positiv, ändlig radie. */
public final class Circle implements Figure {
	private double radius;
	private Point2 center;
	private FigureStyle style;

	public record Data(Point2 center, double radius, int rgb, float lineWeight) implements FigureData {
		@Override
		public Circle toFigure() {
			return new Circle(this);
		}
	}

	public Circle(Data data) {
		this(data.center(), data.radius(), new FigureStyle(new Color(data.rgb()), data.lineWeight(), false));
	}

	/** Skapar cirkeln. Null och ogiltig radie ska avvisas. */
	public Circle(Point2 center, double radius) {
		this(center, radius, new FigureStyle(Color.BLACK, 1f, false));
	}

	public Circle(Point2 center, double radius, FigureStyle style) {
		Objects.requireNonNull(center);
		Objects.requireNonNull(style);
		if (!Double.isFinite(radius) || radius <= 0) {
			throw new IllegalArgumentException("Radie måste vara positiv och ändlig.");
		}

		this.radius = radius;
		this.center = center;
		this.style = style;
	}

	@Override
	public Data toData() {
		return new Data(center, radius, style.color().getRGB(), style.lineWeight());
	}

	@Override
	public void draw(DrawingContext context) {
		context.circle(center, radius, style);
	}

	@Override
	public Point2 getCenter() {
		return center;
	}

	public FigureStyle getStyle() {
		return style;
	}

	@Override
	public void setStyle(FigureStyle style) {
		Objects.requireNonNull(style);
		this.style = style;
	}

	@Override
	public void move(double dx, double dy) {
		Point2 nextCenter = center.translated(dx, dy);
		center = nextCenter;
	}

	@Override
	public void rotate(double radians) {
		rotate(radians, center);
	}

	@Override
	public void rotate(double radians, Point2 pivot) {
		Point2 nextCenter = center.rotated(radians, pivot);
		center = nextCenter;
	}

	@Override
	public void scale(double factor) {
		double nextRadius = radius * factor;
		radius = nextRadius;

	}
}
