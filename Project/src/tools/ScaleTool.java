package tools;

import java.awt.Color;
import java.util.List;

import commands.History;
import commands.ScaleCommand;
import figures.Figure;
import geometry.HitTest;
import geometry.Point2;
import model.DrawingDocument;
import model.Selection;
import rendering.DrawingContext;
import style.FigureStyle;

public class ScaleTool implements Tool {

	private final DrawingDocument document;
	private final Selection selection;
	private final History history;
	private Figure target;
	private Point2 last;
	private Point2 start;
	

	public ScaleTool(DrawingDocument document, Selection selection, History history) {
		this.document = document;
		this.selection = selection;
		this.history = history;
	}

	@Override
	public void pressed(Point2 point, boolean extend) {
		target = null;
		if (!extend)
			selection.clear();
		var figures = document.figures();
		for (int i = figures.size() - 1; i >= 0; i--)
			if (HitTest.hits(figures.get(i), point)) {
				target = figures.get(i);
				selection.toggle(target);
				break;
			}
		// Shift används enbart för att bygga markering, inte för flyttning.
		if (extend)
			target = null;
		last = point;
		start = point;

	}

	@Override
	public void dragged(Point2 point) {
		last = point;
	}

	@Override
	public void released(Point2 point) {
		try {
			if (target != null) {
				last = point;
				Point2 center = target.getCenter();
				double before = center.distance(start);
				double after = center.distance(point);

				if (before > 0 && after > 0) {
					double factor = after / before; // skalningsfaktorn
					if (Math.abs(factor - 1) > 0) {
						history.execute(new ScaleCommand(document, target, factor));
					}
				}
			}
		} finally {
			cancel();
		}

	}

	@Override
	public void cancel() {
		target = null;
		start = null;
		last = null;

	}

	@Override
	public void drawPreview(DrawingContext context) {
		if (target != null && start != null && last != null) {
			Point2 figureCenter = target.getCenter();
			if (figureCenter == null) {
				return;
			}
			double before = figureCenter.distance(start);
			double after = figureCenter.distance(last);
			if (before > 0 && after > 0) {
				context.line(figureCenter.translated(-5, 0), figureCenter.translated(5, 0), new FigureStyle(Color.BLACK, 1f, false));
				context.line(figureCenter.translated(0, -5), figureCenter.translated(0, 5), new FigureStyle(Color.BLACK, 1f, false));
				context.line(figureCenter, last, new FigureStyle(Color.BLACK, 1f, false));
				double factor = after / before;

				target.draw(new DrawingContext() {

					@Override
					public void line(Point2 a, Point2 b, FigureStyle style) {
						context.line(a.scaled(factor, figureCenter), b.scaled(factor, figureCenter),
								new FigureStyle(Color.GRAY, style.lineWeight(), style.filled()));
					}

					@Override
					public void circle(Point2 circleCenter, double radius, FigureStyle style) {
						context.circle(circleCenter.scaled(factor, figureCenter), radius * factor,
								new FigureStyle(Color.GRAY, style.lineWeight(), style.filled()));

					}

					@Override
					public void polygon(List<Point2> vertices, FigureStyle style) {
						context.polygon(vertices.stream().map(p -> p.scaled(factor, figureCenter)).toList(),
								new FigureStyle(Color.GRAY, style.lineWeight(), style.filled()));
					}
				});

			}
		}
	}

}
