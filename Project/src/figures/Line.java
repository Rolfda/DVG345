package figures;

import java.awt.*;
import geometry.Point2;
import rendering.DrawingContext;
import java.util.Objects;

/** Exempelfigur: en sträcka mellan två punkter. */
public final class Line implements Figure {
	private Point2 start;
	private Point2 end;
	private float lineWeight;
	private Color colour;

	/** Skapar en sträcka. Sammanfallande ändpunkter är tillåtna. */
	public Line(Point2 start, Point2 end) {
		this(start, end, 1f);
	}

	public Line(Point2 start, Point2 end, float lineWeight) {
		if (lineWeight <= 0) throw new IllegalArgumentException("line weight");
		this.start = Objects.requireNonNull(start, "start");
		this.end = Objects.requireNonNull(end, "end");
		this.lineWeight = lineWeight;
		colour = Color.BLACK;
	}

	@Override
	public void draw(DrawingContext context) {
		context.line(start, end, lineWeight, colour);
	}

	@Override
	public void move(double dx, double dy) {
		Point2 nextStart = start.translated(dx, dy);
		Point2 nextEnd = end.translated(dx, dy);
		start = nextStart;
		end = nextEnd;
	}

	@Override
	public Point2 getCenter() {
		return start.midpoint(end);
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
}
