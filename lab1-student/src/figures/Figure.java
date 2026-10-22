package figures;

import geometry.Point2;

/** En figur med identitet, ritförmåga och ett geometriskt centrum. */
public interface Figure extends Drawable {
    /**
   * Returnerar centrum utan att ändra figuren. Värdet får beräknas ur geometrin.
   */
    Point2 getCenter();
}
