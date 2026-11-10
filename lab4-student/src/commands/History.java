package commands;

import java.util.ArrayDeque;
import java.util.Deque;

/** LABB4: implementera historiken. Fält och metodsignaturer är givna. */
public final class History {
	private final Deque<Command> undoStack = new ArrayDeque<>();
	private final Deque<Command> redoStack = new ArrayDeque<>();

	public void execute(Command command) {
		throw new UnsupportedOperationException("LABB4: implementera execute");
	}

	public void undo() {
		throw new UnsupportedOperationException("LABB4: implementera undo");
	}

	public void redo() {
		throw new UnsupportedOperationException("LABB4: implementera redo");
	}

	public int undoCount() {
		throw new UnsupportedOperationException("LABB4: implementera undoCount");
	}

	public int redoCount() {
		throw new UnsupportedOperationException("LABB4: implementera redoCount");
	}
}
