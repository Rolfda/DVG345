package figures;

import geometry.Point2;
import java.awt.Color;
import rendering.DrawingContext;
import style.FigureStyle;
import figures.Rectangle.Data;

/** STUDENTUPPGIFT: axelparallell kvadrat med positiv, ändlig sidlängd. */
public final class Square implements Figure {
	private Rectangle rectangle;

	/** Skapar kvadraten. Null avvisas; även beräknade hörn ska vara ändliga. */
	public Square(Point2 topLeft, double side) {
		rectangle = new Rectangle(topLeft, side, side);
	}

	public Square(Point2 topLeft, double side, FigureStyle style) {
		rectangle = new Rectangle(topLeft, side, side, style);
	}

	public Square(Point2[] vertices, FigureStyle style) {
		if (vertices[0].distance(vertices[1]) != vertices[0].distance(vertices[3])) {
			throw new IllegalArgumentException();
		}
		rectangle = new Rectangle(vertices, style);
	}

	public Square(Data data) {
		this(data.vertices(), new FigureStyle(new Color(data.rgb()), data.lineWeight(), false));
	}

	@Override
	public Data toData() {
		return rectangle.toData();
	}

	@Override
	public void draw(DrawingContext context) {
		rectangle.draw(context);
	}

	@Override
	public Point2 getCenter() {
		return rectangle.getCenter();
	}

	@Override
	public void setStyle(FigureStyle style) {
		rectangle.setStyle(style);
	}

	@Override
	public void move(double dx, double dy) {
		rectangle.move(dx, dy);
	}

	@Override
	public void rotate(double radians) {
		rectangle.rotate(radians);
	}

	@Override
	public void rotate(double radians, Point2 pivot) {
		rectangle.rotate(radians, pivot);
	}

	@Override
	public void scale(double factor) {
		rectangle.scale(factor);
	}
}
