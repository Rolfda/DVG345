package geometry;

/**
 * Ett oföränderligt koordinatvärde. Skärmens positiva y-led går nedåt.
 * 
 * @param x ändlig x-koordinat
 * @param y ändlig y-koordinat
 */
public record Point2(double x, double y) {
    public Point2 {
        if (!Double.isFinite(x) || !Double.isFinite(y))
            throw new IllegalArgumentException("Koordinater måste vara ändliga.");
    }

    /** Härlett mittvärde utan överflöd vid addition av stora koordinater. */
    public Point2 midpoint(Point2 other) {
        java.util.Objects.requireNonNull(other, "other");
        return new Point2(x / 2 + other.x / 2, y / 2 + other.y / 2);
    }
}
