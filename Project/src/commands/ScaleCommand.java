package commands;

import figures.Figure;
import model.DrawingDocument;

public class ScaleCommand implements Command{
	private final DrawingDocument document;
	private final Figure figure;
	private final double factor;
	

	public ScaleCommand(DrawingDocument document, Figure figure, double factor) {
		this.document = document;
		this.figure = figure;
		this.factor = factor;
		
	}
	@Override
	public void execute() {
		figure.scale(factor);
		document.changed();
		
	}

	@Override
	public void undo() {
		figure.scale(1.0 / factor);	//skalar tillbaka, tex 1/2 = 0.5 om figuren först dubblades
		document.changed();
		
	}

}
