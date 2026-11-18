package style;

import java.awt.Color;
import java.util.Objects;

public record FigureStyle(Color color, float lineWeight, boolean filled) {
	public FigureStyle {
		Objects.requireNonNull(color);
		if (!Float.isFinite(lineWeight) || lineWeight <= 0) {
			throw new IllegalArgumentException("line weight");
		}
	}
}
