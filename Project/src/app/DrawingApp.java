package app;

import model.DrawingDocument;
import model.Selection;
import persistence.*;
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
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;
import javax.swing.filechooser.FileSystemView;

import commands.History;
import commands.RotateCommand;
import commands.ScaleCommand;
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
			List<FigureCodec<?>> codecs = new ArrayList<>();
			codecs.add(new CircleCodec());
			codecs.add(new LineCodec());
			codecs.add(new RectangleCodec());
			codecs.add(new TriangleCodec());
			codecs.add(new GroupCodec());

			var figures = new ArrayList<Figure>();
			var mapper = new FigureMapper(codecs);
			var drawingStore = new JsonDrawingStore(mapper);
			var document = new DrawingDocument(figures);
			var selection = new Selection();
			var panel = new DrawingPanel(document, selection);
			var history = new History();
			var toolbar = new JPanel();
			var statusPanel = new JPanel(new GridLayout(3, 1));
			var status = new JLabel("Verktyg: Flytta");
			var colorStatus = new JLabel("Färg: Svart");
			var lineWeightStatus = new JLabel("Tjocklek 1");
			var sideToolBar = new JPanel(new GridLayout(5, 2, 8, 8));

			statusPanel.add(status);
			statusPanel.add(colorStatus);
			statusPanel.add(lineWeightStatus);
			statusPanel.setVisible(true);

			final JComboBox<String> shapes = new JComboBox<String>(new String[] {
					"Cirkel", "Rektangel", "Kvadrat", "Linje", "Rätvinklig triangel", "Liksidig triangel" });
			final JComboBox<String> colors = new JComboBox<String>(new String[] { "Svart", "Röd", "Grön", "Blå" });

			final SpinnerModel spinnerModel = new SpinnerNumberModel(2, 1, 100, 1);
			final JSpinner spinner = new JSpinner(spinnerModel);
			sideToolBar.add(new JLabel("Figur:"));
			sideToolBar.add(shapes);
			sideToolBar.add(new JLabel("Färg"));
			sideToolBar.add(colors);
			sideToolBar.add(new JLabel("Linjetjocklek"));
			sideToolBar.add(spinner);
			JPanel controls = new JPanel(new BorderLayout(8, 12));
			controls.add(sideToolBar, BorderLayout.NORTH);

			sideToolBar.add(new JLabel("Skalning"));
			final JTextField scaleField = new JTextField("Faktor", 0);
			scaleField.addActionListener(event -> {
				double factor = Double.parseDouble(scaleField.getText().trim());
				panel.cancelGesture();
				for (Figure figure : selection.figures()) {
					history.execute(new ScaleCommand(document, figure, factor));
				}
				panel.repaint();
			});
			sideToolBar.add(scaleField);

			sideToolBar.add(new JLabel("Rotation"));
			final JTextField rotateField = new JTextField("Grader", 0);
			rotateField.addActionListener(event -> {
				double degrees = Double.parseDouble(rotateField.getText().trim());
				double angle = Math.toRadians(-degrees);
				panel.cancelGesture();
				for (Figure figure : selection.figures()) {
					history.execute(new RotateCommand(document, figure, angle));
				}
				panel.repaint();
			});
			sideToolBar.add(rotateField);

			shapes.addActionListener(event -> {
				switch (shapes.getSelectedIndex()) {
					case 0 -> {
						panel.setTool(new CircleTool(document, history));
						status.setText("Verktyg: Cirkel");
					}
					case 1 -> {
						panel.setTool(new RectangleTool(document, history));
						status.setText("Verktyg: Rektangel");
					}
					case 2 -> {
						panel.setTool(new SquareTool(document, history));
						status.setText("Verktyg: Kvadrat");
					}
					case 3 -> {
						panel.setTool(new LineTool(document, history));
						status.setText("Verktyg: Linje");
					}
					case 4 -> {
						panel.setTool(new TriangleTool(document, history));
						status.setText("Verktyg: Rätvinklig triangel");
					}
					case 5 -> {
						panel.setTool(new EquilateralTriangleTool(document, history));
						status.setText("Verktyg: Likvinklig triangel");
					}
				}
			});
			colors.addActionListener(event -> {
				switch (colors.getSelectedIndex()) {
					case 0 -> colorStatus.setText("Färg: Svart");
					case 1 -> colorStatus.setText("Färg: Röd");
					case 2 -> colorStatus.setText("Färg: Grön");
					case 3 -> colorStatus.setText("Färg: Blå");
				}
			});
			spinner.addChangeListener(event -> {
				lineWeightStatus.setText("Tjocklek: " + spinner.getValue());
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
				float lineWeight = 1f;
				switch (colors.getSelectedIndex()) {
					case 0 -> color = Color.BLACK;
					case 1 -> color = Color.RED;
					case 2 -> color = Color.GREEN;
					case 3 -> color = Color.BLUE;
				}

				lineWeight = ((Number) spinner.getValue()).floatValue();

				for (Figure figure : selection.figures()) {
					history.execute(new StyleCommand(document, figure, new FigureStyle(color, lineWeight, false)));
				}
			});
			toolbar.add(setStyle);

			panel.setTool(new MoveTool(document, selection, history));
			JFrame frame = new JFrame("DVG345 – Projekt");
			frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
			frame.add(toolbar, BorderLayout.NORTH);
			frame.add(panel, BorderLayout.CENTER);
			frame.add(statusPanel, BorderLayout.SOUTH);
			((JComponent) frame.getContentPane()).setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 0));
			frame.add(controls, BorderLayout.WEST);
			frame.pack();
			frame.setLocationByPlatform(true);
			frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
			frame.setVisible(true);

			var unsavedIndicator = new JLabel("");
			document.addListener(() -> {
				unsavedIndicator.setText("* Unsaved changes");
				frame.setTitle("DVG345 – Projekt *");
			});

			JButton open = new JButton("öppna");
			JButton save = new JButton("spara");

			save.addActionListener(event -> {
				var fileChooser = new JFileChooser(FileSystemView.getFileSystemView().getHomeDirectory());
				int r = fileChooser.showSaveDialog(null);

				if (r == JFileChooser.APPROVE_OPTION) {
					try {
						drawingStore.save(Paths.get(fileChooser.getSelectedFile().getAbsolutePath()), document.figures());
						unsavedIndicator.setText("");
						frame.setTitle("DVG345 – Projekt");
					} catch (IOException e) {
						unsavedIndicator.setText(e.getLocalizedMessage());
					}
				}
			});

			open.addActionListener(event -> {
				var fileChooser = new JFileChooser(FileSystemView.getFileSystemView().getHomeDirectory());
				int r = fileChooser.showOpenDialog(null);
				if (r == JFileChooser.APPROVE_OPTION) {
					try {
						document.replace(drawingStore.load(Paths.get(fileChooser.getSelectedFile().getAbsolutePath())));
						unsavedIndicator.setText("");
						frame.setTitle("DVG345 – Projekt");
						history.clearHistory();
					} catch (IOException e) {
						unsavedIndicator.setText(e.getLocalizedMessage());
					}
				}
			});

			toolbar.add(open);
			toolbar.add(save);
			toolbar.add(unsavedIndicator);

				frame.addWindowListener(new WindowAdapter() {
				@Override 
				public void windowClosing(WindowEvent event) {
					boolean hasUnsavedChanges = !unsavedIndicator.getText().isEmpty();

					if (!hasUnsavedChanges) {
						System.exit(0);
						return;
					}

					String[] options = {"Spara", "Spara inte", "Avbryt"};

					int choice = JOptionPane.showOptionDialog(
						frame,
						"Det finns osparade ändringar, vad vill du göra?",
						"Osparade ändringar",
						JOptionPane.DEFAULT_OPTION,
						JOptionPane.WARNING_MESSAGE,
						null,
						options,
						options[0]);

					if (choice == 0) {
						save.doClick();
						if (!unsavedIndicator.getText().isEmpty()) {
							return; //Save canceled
						}
					} else if (choice !=1) {
						return;
					}

					System.exit(0);
				}
			});
		});
	}
}
