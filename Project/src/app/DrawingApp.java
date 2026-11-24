package app;

import model.DrawingDocument;
import model.Selection;
import style.FigureStyle;
import tools.CircleTool;
import tools.EquilateralTriangleTool;
import tools.MoveTool;
import tools.RectangleTool;
import tools.LineTool;
import tools.RotateTool;
import tools.ScaleTool;
import tools.SquareTool;
import tools.TriangleTool;

import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.*;
import commands.History;
import commands.StyleCommand;
import figures.Figure;
import commands.GroupCommand;

/** Kopplingspunkt för dokument, verktyg och vy. */
public final class DrawingApp {
	private static boolean canSplit(figures.Figure figure) {
		return !figure.parts().isEmpty();
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			var document = new DrawingDocument(DemoContent.create());
			var selection = new Selection();
			var panel = new DrawingPanel(document, selection);
			var history = new History();
			var toolbar = new JPanel();
			var status = new JLabel("Verktyg: Flytta");
			var style = new JLabel("Style");

			JButton move = new JButton("Flytta / markera");
			JButton circle = new JButton("Cirkel");
			JButton line = new JButton("Line");
			JButton rectangle = new JButton("Rectangle");
			JButton square = new JButton("Square");
			JButton triangle = new JButton("Triangle");
			JButton equilateralTriangle = new JButton("Likbent triangel");
			move.addActionListener(event -> {
				panel.setTool(new MoveTool(document, selection, history));
				status.setText("Verktyg: Flytta");
			});
			circle.addActionListener(event -> {
				panel.setTool(new CircleTool(document, history));
				status.setText("Verktyg: Cirkel");
			});
			line.addActionListener(event -> {
				panel.setTool(new LineTool(document, history));
				status.setText("Verktyg: Line");
			});
			rectangle.addActionListener(event -> {
				panel.setTool(new RectangleTool(document, history));
				status.setText("Verktyg: Rectangle");
			});
			square.addActionListener(event -> {
				panel.setTool(new SquareTool(document, history));
				status.setText("Verktyg: Square");
			});
			triangle.addActionListener(event -> {
				panel.setTool(new TriangleTool(document, history));
				status.setText("Verktyg: Triangle");
			});
			equilateralTriangle.addActionListener(event -> {
				panel.setTool(new EquilateralTriangleTool(document, history));
				status.setText("Verktyg: Equilateral triangle");
			});
			toolbar.add(move);
			toolbar.add(circle);
			toolbar.add(line);
			toolbar.add(rectangle);
			toolbar.add(square);
			toolbar.add(triangle);
			toolbar.add(equilateralTriangle);

			JButton group = new JButton("Gruppera");
			JButton split = new JButton("Dela upp");
			group.addActionListener(event -> {
				panel.cancelGesture();
				if (selection.figures().size() >= 2)
					history.execute(new GroupCommand(document, selection, false));
				panel.repaint();
			});
			split.addActionListener(event -> {
				panel.cancelGesture();
				if (selection.figures().stream().anyMatch(DrawingApp::canSplit))
					history.execute(new GroupCommand(document, selection, true));
				panel.repaint();
			});
			toolbar.add(group);
			toolbar.add(split);

			JButton undo = new JButton("Ångra");
			JButton redo = new JButton("Gör om");
			undo.addActionListener(event -> {
				panel.cancelGesture();
				history.undo();
				selection.clear();
				panel.repaint();
			});
			redo.addActionListener(event -> {
				panel.cancelGesture();
				history.redo();
				selection.clear();
				panel.repaint();
			});
			toolbar.add(undo);
			toolbar.add(redo);

			JButton rotate = new JButton("Rotera");
			rotate.setToolTipText(
					"Markera en figur eller grupp och dra runt dess centrum. Shift-klick bygger markering.");
			rotate.addActionListener(event -> {
				panel.setTool(new RotateTool(document, selection, history));
				status.setText(
						"Rotera: dra runt markerade figurers centrum; Shift-klick markerar flera. Esc avslutar.");
			});
			toolbar.add(rotate);
			
			JButton scale = new JButton("Skala");
			scale.setToolTipText("Markera en figur eller grupp för att skala den");
			scale.addActionListener(event -> {
				panel.setTool(new ScaleTool(document, selection, history));	
			});
			toolbar.add(scale);

			JButton setStyle = new JButton("Change style");
			setStyle.addActionListener(event -> {
				for (Figure figure : selection.figures()) {
					history.execute(new StyleCommand(document, figure, new FigureStyle(Color.RED, 3f, false)));
				}
			});
			toolbar.add(setStyle);
			toolbar.add(style);

			panel.setTool(new MoveTool(document, selection, history));
			JFrame frame = new JFrame("DVG345 – Projekt");
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			frame.add(toolbar, BorderLayout.NORTH);
			frame.add(panel, BorderLayout.CENTER);
			frame.add(status, BorderLayout.SOUTH);
			frame.pack();
			frame.setLocationByPlatform(true);
			frame.setVisible(true);
		});
	}
}
