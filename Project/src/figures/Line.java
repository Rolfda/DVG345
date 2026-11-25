package figures;

import java.awt.*;
import geometry.Point2;
import rendering.DrawingContext;
import style.FigureStyle;

import java.util.Objects;

/** Exempelfigur: en sträcka mellan två punkter. */
public final class Line implements Figure {
	private Point2 start;
	private Point2 end;
	private FigureStyle style;

	public record Data(Point2 start, Point2 end, int rgb, float lineWeight) implements FigureData {
		@Override
		public Line toFigure() {
			return new Line(this);
		}
	}

	public Line(Data data) {
		this(data.start(), data.end());
	}

	/** Skapar en sträcka. Sammanfallande ändpunkter är tillåtna. */
	public Line(Point2 start, Point2 end) {
		this(start, end, new FigureStyle(Color.BLACK, 1f, false));
	}

	public Line(Point2 start, Point2 end, FigureStyle style) {
		Objects.requireNonNull(style);
		this.start = Objects.requireNonNull(start, "start");
		this.end = Objects.requireNonNull(end, "end");
		this.style = style;
	}

	@Override
	public Data toData() {
		return new Data(start, end, style.color().getRGB(), style.lineWeight());
	}

	@Override
	public Point2 getCenter() {
		return start.midpoint(end);
	}

	@Override
	public void setStyle(FigureStyle style) {
		Objects.requireNonNull(style);
		this.style = style;
	}

	@Override
	public void draw(DrawingContext context) {
		context.line(start, end, style);
	}

	@Override
	public void move(double dx, double dy) {
		Point2 nextStart = start.translated(dx, dy);
		Point2 nextEnd = end.translated(dx, dy);
		start = nextStart;
		end = nextEnd;
	}

	@Override
	public void rotate(double radians) {
		rotate(radians, getCenter());
	}

	@Override
	public void rotate(double radians, Point2 pivot) {
		Point2 nextStart = start.rotated(radians, pivot);
		Point2 nextEnd = end.rotated(radians, pivot);
		start = nextStart;
		end = nextEnd;
	}

	@Override
	public void scale(double factor) {
		Point2 center = getCenter();
		Point2 nextStart = start.scaled(factor, center);
		Point2 nextEnd = end.scaled(factor, center);
		start = nextStart;
		end = nextEnd;
	}
}
