package model;

import figures.CompositeFigure;
import figures.Figure;
import java.util.ArrayList;
import java.util.List;

/** Gruppoperationer. Identitet och barnens ordning bevaras. */
public final class Groups {
	/**
	 * Grupperar minst två markerade toppnivåfigurer, annars sker ingen ändring.
	 * Barnen återanvänds i dokumentets ritordning. Gruppen ersätter de valda
	 * figurerna vid den översta valda figurens plats och blir ensam markerad.
	 * Koordinater ändras inte. Dokumentets replace validerar den nya strukturen.
	 */
	public static void group(DrawingDocument document, Selection selection) {
		int index = 0;
		List<Figure> parts = new ArrayList<>();
		List<Figure> result = new ArrayList<>();
		
		for (Figure figure : document.figures()) {
			if (selection.contains(figure)) {
				index = result.size();
				parts.add(figure);
			} else {
				result.add(figure);
			}
		}
		if (parts.size() < 2) return;

		var compositeFigure = new CompositeFigure(parts);
		result.add(index, compositeFigure);
		document.replace(result);
		selection.clear();
		selection.toggle(compositeFigure);
	}

	/**
	 * Ersätter varje markerad toppnivåfigur med dess direkta barn i ritordning.
	 * En figur utan barn, även en tom sammansättning, blir kvar på samma plats.
	 * Nästlade grupper förblir grupper. Identitet och koordinater bevaras.
	 * Ersättningsfigurerna och markerade figurer utan barn blir markerade;
	 * övriga figurer ligger kvar. Figuren och dess barnlista ändras inte.
	 * Dokumentet ändras med replace först när hela nästa toppnivålista är byggd.
	 */
	public static void ungroup(DrawingDocument document, Selection selection) {
		List<Figure> result = new ArrayList<>();
		List<Figure> parts;
		List<Figure> nextSelection = new ArrayList<>();

		for (Figure figure : document.figures()) {
			if (selection.contains(figure)) {
				parts = figure.parts();
				if (parts.isEmpty()) {
					result.add(figure);
					nextSelection.add(figure);
				} else {
					result.addAll(parts);
					nextSelection.addAll(parts);
				}
			} else {
				result.add(figure);
			}
		}

		document.replace(result);
		selection.clear();
		for (Figure figure : nextSelection) {
			selection.toggle(figure);
		}
	}
}
