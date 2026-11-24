package tools;

import java.awt.Color;
import java.util.Arrays;
import java.util.Objects;

import commands.AddCommand;
import commands.History;
import figures.Square;
import geometry.Point2;
import model.DrawingDocument;
import rendering.DrawingContext;
import style.FigureStyle;

public class SquareTool implements Tool {
	private final DrawingDocument document;
	private final History history;
	private Point2[] vertices;

	public SquareTool(DrawingDocument document, History history) {
		this.document = document;
		this.history = history;
		vertices = new Point2[4];
	}

	@Override
	public void pressed(Point2 point, boolean extend) {
		vertices[0] = point;
	}

	@Override
	public void dragged(Point2 point) {
		Objects.requireNonNull(point);
		if (vertices[0] == null) return;

		double side = vertices[0].distance(point);
		vertices[1] = new Point2(vertices[0].x() + side, vertices[0].y());
		vertices[2] = new Point2(vertices[0].x() + side, vertices[0].y() + side);
		vertices[3] = new Point2(vertices[0].x(), vertices[0].y() + side);
	}

	@Override
	public void released(Point2 point) {
		Objects.requireNonNull(point);
		if (vertices[0] != null) {
			double side = vertices[0].distance(point);
			if (side > 0) {
				// TODO: read current selected style.
				try {
					history.execute(new AddCommand(document, new Square(vertices[0], side)));
				} catch (IllegalArgumentException e) {
					cancel();
				}
			}
		}
		cancel();
	}

	@Override
	public void cancel() {
		for (int i = 0; i < vertices.length; i++) {
			vertices[i] = null;
		}
	}

	@Override
	public void drawPreview(DrawingContext context) {
		if (vertices[0] != null && vertices[1] != null && vertices[2] != null && vertices[3] != null) {
			double side = vertices[0].distance(vertices[2]);
			if (side > 0)
				context.polygon(Arrays.asList(vertices), new FigureStyle(Color.BLACK, 1f, false));
		}
	}

}
