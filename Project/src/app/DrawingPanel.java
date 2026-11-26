package app;

import figures.Figure;
import geometry.Point2;
import model.DrawingDocument;
import model.Selection;
import rendering.DrawingContext;
import style.FigureStyle;
import tools.Tool;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import javax.swing.*;

/**
 * Swing-adapter: omvandlar musdata, visar dokument, markering och
 * förhandsvisning.
 */
public final class DrawingPanel extends JPanel {
	private static final long serialVersionUID = 1L;
	private final DrawingDocument document;
	private final Selection selection;
	private Tool tool;

	public DrawingPanel(List<Figure> figures) {
		this(new DrawingDocument(figures), new Selection());
	}

	public DrawingPanel(DrawingDocument document, Selection selection) {
		this.document = document;
		this.selection = selection;
		setBackground(Color.WHITE);
		//setPreferredSize(new Dimension(1920, 1080));
		document.addListener(this::repaint);
		MouseAdapter mouse = new MouseAdapter() {
			private Point2 point(MouseEvent event) {
				return new Point2(event.getX(), event.getY());
			}

			@Override
			public void mousePressed(MouseEvent event) {
				if (tool != null && SwingUtilities.isLeftMouseButton(event)) {
					requestFocusInWindow();
					tool.pressed(point(event), event.isShiftDown());
					repaint();
				}
			}

			@Override
			public void mouseDragged(MouseEvent event) {
				if (tool != null && (event.getModifiersEx() & InputEvent.BUTTON1_DOWN_MASK) != 0) {
					tool.dragged(point(event));
					repaint();
				}
			}

			@Override
			public void mouseReleased(MouseEvent event) {
				if (tool != null && SwingUtilities.isLeftMouseButton(event)) {
					tool.released(point(event));
					repaint();
				}
			}
		};
		addMouseListener(mouse);
		addMouseMotionListener(mouse);
		getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("ESCAPE"), "cancel");
		getActionMap().put("cancel", new AbstractAction() {
			@Override
			public void actionPerformed(ActionEvent event) {
				cancelGesture();
			}
		});
	}

	public void cancelGesture() {
		if (tool != null)
			tool.cancel();
		repaint();
	}

	public void setTool(Tool tool) {
		cancelGesture();
		this.tool = tool;
		repaint();
	}

	@Override
	protected void paintComponent(Graphics graphics) {
		super.paintComponent(graphics);
		Graphics2D copy = (Graphics2D) graphics.create();
		try {
			copy.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
			var context = new AwtDrawingContext(copy);
			copy.setColor(Color.BLACK);
			for (Figure figure : document.figures())
				figure.draw(context);

			DrawingContext selectionContext = new DrawingContext() {
				private FigureStyle highlightStyle(FigureStyle style) {
					return new FigureStyle(new Color(0, 110, 190), style.lineWeight() + 2f, style.filled());
				}

				@Override
				public void line(Point2 start, Point2 end, FigureStyle style) {
					context.line(start, end, highlightStyle(style));
				}

				@Override
				public void circle(Point2 center, double radius, FigureStyle style) {
					context.circle(center, radius, highlightStyle(style));
				}

				@Override
				public void polygon(List<Point2> vertices, FigureStyle style) {
					context.polygon(vertices, highlightStyle(style));
				}
			};

			for (Figure figure : selection.figures())
				figure.draw(selectionContext);
			if (tool != null)
				tool.drawPreview(context);
		} finally {
			copy.dispose();
		}
	}
}
