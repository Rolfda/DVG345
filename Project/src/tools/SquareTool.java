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

public class SquareTool implements Tool{
	private final DrawingDocument document;
	private final History history;
	private Point2 topLeft;
	private Point2 end;
	private Point2[] vertices;

	public SquareTool(DrawingDocument document, History history) {
		this.document = document;
		this.history = history;
		vertices=new Point2[4];
	}

	@Override
	public void pressed(Point2 point, boolean extend) {
		topLeft = point;
		end = point;
		vertices[0]=topLeft;
	}

	@Override
	public void dragged(Point2 point) {
		Objects.requireNonNull(point);
		end = point;
		double side=topLeft.distance(point);
		vertices[1]=new Point2(topLeft.x()+side, topLeft.y());
		vertices[2]=new Point2(topLeft.x()+side, topLeft.y()+side);
		vertices[3]=new Point2(topLeft.x(), topLeft.y()+side);
	}

	@Override
	public void released(Point2 point) {
		Objects.requireNonNull(point);
		if (topLeft != null) {
			double side = topLeft.distance(point);
			if (side > 0) {
				// TODO: read current selected style.
				try {
					history.execute(new AddCommand(document, new Square(topLeft, side)));
				} catch (IllegalArgumentException e) {
					cancel();
				}
			}
		}
		cancel();
	}

	@Override
	public void cancel() {
		topLeft = null;
		end = null;
	}

	@Override
	public void drawPreview(DrawingContext context) {
		if (topLeft != null && end != null) {
			double side = topLeft.distance(end);
			if (side > 0)
				context.polygon(Arrays.asList(vertices), new FigureStyle(Color.BLACK, 1f, false));
		}
	}

}
