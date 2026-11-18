package tools;

import java.awt.Color;
import java.util.Objects;

import commands.AddCommand;
import commands.History;
import figures.Line;
import geometry.Point2;
import model.DrawingDocument;
import rendering.DrawingContext;
import style.FigureStyle;

public class LineTool implements Tool{
	
	private final DrawingDocument document;
	private final History history;
	private Point2 start;
	private Point2 end;
	
	
	public LineTool(DrawingDocument document, History history) {
		this.document = document;
		this.history = history;
	}

	@Override
	public void pressed(Point2 point, boolean extend) {
		// TODO Auto-generated method stub
		start=point;
		end=point;
	}

	@Override
	public void dragged(Point2 point) {
		// TODO Auto-generated method stub
		end=point;
	}

	@Override
	public void released(Point2 point) {
		// TODO Auto-generated method stub
		Objects.requireNonNull(point);
		if (start != null) {
			double length = start.distance(point);
			if (length > 0) {
				end=new Point2(point.x(),point.y());
				history.execute(new AddCommand(document, new Line(start, end)));
			}
		}
		cancel();
	}

	@Override
	public void cancel() {
		// TODO Auto-generated method stub
		start=null;
		end=null;
	}

	@Override
	public void drawPreview(DrawingContext context) {
		if (start != null && end != null) {
			double length = start.distance(end);
			if (length > 0)
				context.line(start, end, new FigureStyle(Color.BLACK, 1f, false));
		}
	}

}
