package figures;

import geometry.Point2;
import rendering.DrawingContext;

/** STUDENTUPPGIFT: axelparallell kvadrat med positiv, ändlig sidlängd. */
public final class Square implements Figure {
	private Rectangle rectangle;

	/** Skapar kvadraten. Null avvisas; även beräknade hörn ska vara ändliga. */
	public Square(Point2 topLeft, double side) {
		rectangle = new Rectangle(topLeft, side, side, 1f);
	}

	public Square(Point2 topLeft, double side, float lineWeight) {
		rectangle = new Rectangle(topLeft, side, side, lineWeight);
	}

	public Square(Point2[] vertices) {
		if(vertices[0].distance(vertices[1])!=vertices[0].distance(vertices[3])) {
			throw new IllegalArgumentException();
		}
		rectangle= new Rectangle(vertices);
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
	public void move(double dx, double dy) {
		rectangle.move(dx, dy);
	}


	@Override 
	public void rotate(double radians){
		rectangle.rotate(radians);
	}
	
	@Override 
	public void rotate(double radians, Point2 pivot){
		rectangle.rotate(radians, pivot);
	}
}
