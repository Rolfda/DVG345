package tools;

import java.util.List;

import commands.History;
import commands.RotateCommand;
import geometry.Point2;
import java.awt.Color;
import model.DrawingDocument;
import model.Selection;
import rendering.DrawingContext;
import style.FigureStyle;

/**
 * Labb 3: direkt rotation under dragning. Escape avslutar utan återställning.
 * RotationGesture äger gestens tillstånd och fasta pivot; figurerna äger
 * geometrin.
 */
public final class RotateTool implements Tool {
	private final DrawingDocument document;
	private final RotationGesture gesture;
	private final History history;

	public RotateTool(DrawingDocument document, Selection selection, History history) {
		this.document = document;
		this.history = history;
		gesture = new RotationGesture(document, selection);
	}

	@Override
	public void pressed(Point2 point, boolean extend) {
		gesture.begin(point, extend);
	}

	@Override
	public void dragged(Point2 point) {
		gesture.advance(point);
	}

	@Override
	public void released(Point2 point) {
		if (!gesture.active())
			return;

		gesture.advance(point);
		var target = gesture.target();
		var pivot = gesture.pivot();
		double radians = gesture.radians();
		cancel();
		
		if (radians != 0)
			history.execute(new RotateCommand(document, target, radians, pivot));
	}


	@Override
	public void cancel() {
		gesture.cancel();
	}

	@Override
	public void drawPreview(DrawingContext context) {
		if (!gesture.active())
			return;

		double radians = gesture.radians();
		var pivot = gesture.pivot();

		gesture.target().draw(new DrawingContext() {
			@Override
			public void line(Point2 a, Point2 b, FigureStyle style) {
				context.line(a.rotated(radians, pivot), b.rotated(radians, pivot), new FigureStyle(Color.GRAY, style.lineWeight(), style.filled()));
			}

			@Override
			public void circle(Point2 center, double radius, FigureStyle style) {
				context.circle(center.rotated(radians, pivot), radius, new FigureStyle(Color.GRAY, style.lineWeight(), style.filled()));
			}

			@Override
			public void polygon(List<Point2> vertices, FigureStyle style) {
				context.polygon(vertices.stream().map(p -> p.rotated(radians, pivot)).toList(), new FigureStyle(Color.GRAY, style.lineWeight(), style.filled()));
			}
		});
		gesture.drawGuide(context);
	}
}
