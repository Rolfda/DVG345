package commands;

import java.util.List;
import figures.Figure;
import model.DrawingDocument;
import style.FigureStyle;

public class StyleCommand implements Command {
	private final DrawingDocument document;
	private final Figure figure;
	private final FigureStyle before;
	private final FigureStyle after;

	public StyleCommand(DrawingDocument document, Figure figure, FigureStyle style) {
		this.document = document;
		this.figure = figure;
		// TODO: get style
		before = style;
		after = style;
	}

	@Override
	public void execute() {
		figure.setStyle(after);
		document.changed();
	}

	@Override
	public void undo() {
		figure.setStyle(before);
		document.changed();
	}
}
