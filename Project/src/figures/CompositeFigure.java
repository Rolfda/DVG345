package figures;

import geometry.Point2;
import geometry.TransformChecks;
import rendering.DrawingContext;
import style.FigureStyle;

import java.util.List;
import java.util.Objects;

/**
 * Sammansättning i världskoordinater. Strukturen är fast efter konstruktion;
 * barnens geometri kan ändras. Inga add/remove-metoder på Figure.
 */
public final class CompositeFigure implements Figure {
	private final List<Figure> parts;

	public record Data(List<FigureData> parts) implements FigureData {
		public Data {
			parts = List.copyOf(parts);
		}

		@Override
		public CompositeFigure toFigure() {
			return new CompositeFigure(this);
		}
	}

	public CompositeFigure(Data data) {
		this(data.parts().stream().map(FigureData::toFigure).toList());
	}

	public CompositeFigure(List<Figure> parts) {
		this.parts = List.copyOf(parts);
	}

	@Override
	public List<Figure> parts() {
		return parts;
	}

	@Override
	public Data toData() {
		return new Data(parts.stream().map(Figure::toData).toList());
	}

	@Override
	public void draw(DrawingContext context) {
		for (Figure figure : parts) {
			figure.draw(context);
		}
	}

	@Override
	public void setStyle(FigureStyle style) {
		for (Figure figure : parts) {
			figure.setStyle(style);
		}
	}

	@Override
	public void move(double dx, double dy) {
		for (Figure figure : parts) {
			TransformChecks.translation(figure, dx, dy);
		}
		for (Figure figure : parts) {
			figure.move(dx, dy);
		}
	}

	@Override
	public Point2 getCenter() {
		double x = 0;
		double y = 0;

		for (Figure figure : parts) {
			x += figure.getCenter().x() / parts.size();
			y += figure.getCenter().y() / parts.size();
		}
		return new Point2(x, y);
	}

	@Override
	public void rotate(double radians) {
		rotate(radians, getCenter());
	}

	@Override
	public void rotate(double radians, Point2 pivot) {
		Objects.requireNonNull(pivot);
		if (!Double.isFinite(radians))
			throw new IllegalArgumentException();

		for (Figure figure : parts) {
			TransformChecks.rotation(figure, radians, pivot);
		}
		for (Figure figure : parts) {
			figure.rotate(radians, pivot);
		}
	}

	/**
	 * för att delarna ska hålla ihop skalas de först kring sitt eget centrum,
	 * och flyttas sedan så de stämmer överens med den sammansatta figurens centrum.
	 */
	@Override
	public void scale(double factor) {
		// TODO TransformChecks?
		Point2 originalCenter = getCenter();
		for (Figure figure : parts) {
			Point2 oldCenter = figure.getCenter();
			figure.scale(factor);
			Point2 newCenter = oldCenter.scaled(factor, originalCenter);
			double dx = newCenter.x() - figure.getCenter().x();
			double dy = newCenter.y() - figure.getCenter().y();
			figure.move(dx, dy);
		}
	}
}
