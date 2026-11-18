package tools;

import java.awt.Color;
import java.util.Arrays;
import java.util.Objects;

import commands.AddCommand;
import commands.History;
import figures.Rectangle;
import geometry.Point2;
import model.DrawingDocument;
import rendering.DrawingContext;

public class RectangleTool implements Tool {
	private final DrawingDocument document;
	private final History history;
	private Point2[] vertices;

	public RectangleTool(DrawingDocument document, History history) {
		this.document = document;
		this.history = history;
		vertices = new Point2[4];
	}

	@Override
	public void pressed(Point2 point, boolean extend) {
		// TODO Auto-generated method stub
		for (int i = 0; i < vertices.length; i++) {
			vertices[i] = point;
		}
	}

	@Override
	public void dragged(Point2 point) {
		// TODO Auto-generated method stub
		vertices[2] = point;
		vertices[1] = new Point2(point.x(), vertices[0].y());
		vertices[3] = new Point2(vertices[0].x(), point.y());
	}

	@Override
	public void released(Point2 point) {
		// TODO Auto-generated method stub
		Objects.requireNonNull(point);
		try {
			if (vertices[0] != null) {
				double length = vertices[0].distance(point);
				if (length > 0) {
					history.execute(new AddCommand(document, new Rectangle(vertices)));
				}
			}
			cancel();
		}
		catch(IllegalArgumentException e) {
			cancel();
		}
	}

	@Override
	public void cancel() {
		// TODO Auto-generated method stub
		for (int i = 0; i < vertices.length; i++) {
			vertices[i] = null;
		}
	}

	@Override
	public void drawPreview(DrawingContext context) {
		// TODO Auto-generated method stub
		if (vertices[0] != null && vertices[1] != null && vertices[2] != null && vertices[3] != null) {
			double length = vertices[0].distance(vertices[2]);
			if (length > 0)
				context.polygon(Arrays.asList(vertices), 1f, Color.BLACK);
		}
	}
}
