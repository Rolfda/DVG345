package app;

import figures.Circle;
import figures.CompositeFigure;
import figures.Figure;
import figures.Line;
import figures.Rectangle;
import figures.Square;
import figures.Triangle;
import geometry.Point2;
import style.FigureStyle;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/** Här sätter gruppen ihop sin första hårdkodade ritning. */
public final class DemoContent {
	private DemoContent() {
	}

	public static List<Figure> create() {
		// List.of skapar här en lista som inte kan ändras.
		// Lägg till egna cirklar, rektanglar och kvadrater när de är implementerade.
		var s = new Square(new Point2(420, 250), 70, new FigureStyle(Color.BLACK, 5f, false));
		var c = new Circle(new Point2(400, 200), 40,new FigureStyle(Color.RED, 3f, false));
		var z = new Circle(new Point2(400, 230), 60);
		List<Figure> f = new ArrayList<>();
		f.add(c);
		f.add(z);
		f.add(s);
		var cfig = new CompositeFigure(f);

		var x = new Rectangle(new Point2(350, 400), 100, 150);
		List<Figure> f2 = new ArrayList<>();
		f2.add(cfig);
		f2.add(x);
		return List.of()
/* 			new Line(new Point2(70, 80), new Point2(300, 80)),
			new Line(new Point2(70, 80), new Point2(70, 260)),
			new Circle(new Point2(250, 250), 50),
			new Rectangle(new Point2(100, 100), 100, 60, new FigureStyle(Color.BLUE, 1f, false)),
			new Square(new Point2(400, 400), 70),
			new Triangle(new Point2(450,150 ), new Point2(450, 300), new Point2(700, 175), new FigureStyle(Color.GREEN, 10f, false)),
			new Triangle(new Point2(0, 0), new Point2(50, 40), new Point2(40, 140)),
			new CompositeFigure(f2)) */;}
}
