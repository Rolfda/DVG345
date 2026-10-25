package app;

import figures.Figure;
import figures.Line;
import figures.Rectangle;
import figures.Square;
import figures.Circle;
import figures.Triangle;
import geometry.Point2;
import java.util.List;

/** Här sätter gruppen ihop sin första hårdkodade ritning. */
public final class DemoContent {
	private DemoContent() {
	}

	public static List<Figure> create() {
		// List.of skapar här en lista som inte kan ändras.
		// Lägg till egna cirklar, rektanglar och kvadrater när de är implementerade.
		return List.of(
				new Line(new Point2(70, 80), new Point2(300, 80)),
				new Line(new Point2(70, 80), new Point2(70, 260)),
				new Circle(new Point2(250, 250), 50),
				new Rectangle(new Point2(100, 100), 100, 60),
				new Square(new Point2(400, 400), 70),
				new Triangle(new Point2(450,150 ), new Point2(450, 300), new Point2(700, 175)),
				new Triangle(new Point2(0, 0), new Point2(50, 40), new Point2(40, 140)));
	}
}
