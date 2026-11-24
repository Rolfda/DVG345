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
import java.awt.GridLayout;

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
			var statusPanel = new JPanel(new GridLayout(3, 1));
			var status = new JLabel("Verktyg: Flytta");
			var statusColor = new JLabel("Färg: Svart");
			var statusThickness = new JLabel("Tjockleck 1");
			var style = new JLabel("Style");
			var sideToolBar = new JPanel();
			statusPanel.add(status);
			statusPanel.add(statusColor);
			statusPanel.add(statusThickness);
			statusPanel.setVisible(true);

			final JComboBox<String> shapes = new JComboBox<String>(new String[] { "Cirkel", "Rektangel", "Kvadrat",
					"Linje", "Rätsidig triangel", "Likbent triangel" });
			final JComboBox<String> colors = new JComboBox<String>(new String[] { "Svart", "Röd", "Grön", "Blå" });
			final JComboBox<String> thickness = new JComboBox<String>(new String[] { "1", "2", "3", "4", "5" });
			sideToolBar.add(new JLabel("Figur:"));
			sideToolBar.add(shapes);
			sideToolBar.add(new JLabel("Färg"));
			sideToolBar.add(colors);
			sideToolBar.add(thickness);
			JPanel controls = new JPanel(new BorderLayout(8, 12));
			controls.add(sideToolBar, BorderLayout.NORTH);

			shapes.addActionListener(event -> {
				switch (shapes.getSelectedIndex()) {
				case 0 -> {
					panel.setTool(new CircleTool(document, history));
					status.setText("Verktyg: Cirkel");
				}
				case 1 -> {
					panel.setTool(new RectangleTool(document, history));
					status.setText("Verktyg: Rectangle");
				}
				case 2 -> {
					panel.setTool(new SquareTool(document, history));
					status.setText("Verktyg: Square");
				}
				case 3 -> {
					panel.setTool(new LineTool(document, history));
					status.setText("Verktyg: Line");
				}
				case 4 -> {
					panel.setTool(new TriangleTool(document, history));
					status.setText("Verktyg: Triangle");
				}
				case 5 -> {
					panel.setTool(new EquilateralTriangleTool(document, history));
					status.setText("Verktyg: Equilateral triangle");
				}
				}
			});
			colors.addActionListener(event -> {
				switch (colors.getSelectedIndex()) {
				case 0 -> statusColor.setText("Färg: Svart");

				case 1 -> statusColor.setText("Färg: Röd");

				case 2 -> statusColor.setText("Färg: Grön");

				case 3 -> statusColor.setText("Färg: Blå");

				}
			});
			thickness.addActionListener(event -> {
				switch (thickness.getSelectedIndex()) {
				case 0 -> statusThickness.setText("Tjockleck 1");

				case 1 -> statusThickness.setText("Tjockleck 2");

				case 2 -> statusThickness.setText("Tjockleck 3");

				case 3 -> statusThickness.setText("Tjockleck 4");

				case 4 -> statusThickness.setText("Tjockleck 5");

				}
			});

			JButton move = new JButton("Flytta / markera");

			move.addActionListener(event -> {
				panel.setTool(new MoveTool(document, selection, history));
				status.setText("Verktyg: Flytta");
			});

			toolbar.add(move);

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
				Color color = Color.BLACK;
				float lineThickness = 1f;
				switch (colors.getSelectedIndex()) {
				case 0 -> color = Color.BLACK;

				case 1 -> color = Color.RED;

				case 2 -> color = Color.GREEN;

				case 3 -> color = Color.BLUE;
				}
				switch (thickness.getSelectedIndex()) {
				case 0 -> lineThickness = 1f;

				case 1 -> lineThickness = 2f;

				case 2 -> lineThickness = 3f;

				case 3 -> lineThickness = 4f;

				case 4 -> lineThickness = 5f;

				}

				for (Figure figure : selection.figures()) {
					history.execute(new StyleCommand(document, figure, new FigureStyle(color, lineThickness, false)));
				}
			});
			toolbar.add(setStyle);
			toolbar.add(style);

			panel.setTool(new MoveTool(document, selection, history));
			JFrame frame = new JFrame("DVG345 – Projekt");
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			frame.add(toolbar, BorderLayout.NORTH);
			frame.add(panel, BorderLayout.CENTER);
			frame.add(statusPanel, BorderLayout.SOUTH);

			frame.add(sideToolBar, BorderLayout.WEST);
			frame.pack();
			frame.setLocationByPlatform(true);
			frame.setVisible(true);
		});
	}

}
