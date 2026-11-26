package persistence;

import figures.Figure;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public interface DrawingStore {
	void save(Path file, List<? extends Figure> figures) throws IOException;
	List<Figure> load(Path file) throws IOException;
}
