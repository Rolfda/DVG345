package figures;

import geometry.Point2;
import java.util.List;

/** Lab3 utökar figurkontraktet med rotation och gemensam åtkomst till barn. */
public interface Figure extends Drawable, Movable, Rotatable, Scalable, Stylable {
	Point2 getCenter();

	/** Exporterar modellvärden utan referenser till levande figurer. */
	FigureData toData();

	/**
	 * Returnerar direkta barn i ritordning utan att ändra figuren.
	 * Ett löv har inga barn. Resultatlistans struktur kan inte ändras av klienten,
	 * men barnobjekten behåller sin identitet och kan ändra geometri.
	 */
	default List<Figure> parts() {
		return List.of();
	}
}
