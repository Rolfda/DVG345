package grading;
import commands.Command;
import commands.History;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Timeout;
import static org.junit.jupiter.api.Assertions.*;

@Timeout(5)
public class HistoryStackTest
  {
  private static final class Probe implements Command
    {
    private final String name;
    private final List<String> calls;
    private final IllegalStateException failure = new IllegalStateException("Avvisat testkommando");
    private boolean rejectExecute;
    private boolean rejectUndo;
    Probe(String name, List<String> calls) { this.name = name; this.calls = calls; }
    public void execute()
      {
      if (rejectExecute) throw failure;
      calls.add(name + "+");
      }
    public void undo()
      {
      if (rejectUndo) throw failure;
      calls.add(name + "-");
      }
    }

  @Test @DisplayName("Historik: privata fält och tomma stackar utan sidoeffekter")
  void emptyHistory()
    {
    Support.assertPrivateInstanceFields(History.class);
    History history = new History();
    history.undo(); history.redo();
    assertEquals(0, history.undoCount());
    assertEquals(0, history.redoCount());
    }

  @Test @DisplayName("Historik: senaste kommandot ångras först och redo återspelar i ordning")
  void stackOrder()
    {
    History history = new History();
    List<String> calls = new ArrayList<>();
    history.execute(new Probe("a", calls));
    history.execute(new Probe("b", calls));
    assertEquals(2, history.undoCount());
    history.undo(); history.undo();
    assertEquals(0, history.undoCount()); assertEquals(2, history.redoCount());
    history.redo(); history.redo();
    assertEquals(List.of("a+", "b+", "b-", "a-", "a+", "b+"), calls);
    assertEquals(2, history.undoCount()); assertEquals(0, history.redoCount());
    }

  @Test @DisplayName("Historik: ny lyckad ändring tömmer redo")
  void newBranch()
    {
    History history = new History();
    List<String> calls = new ArrayList<>();
    history.execute(new Probe("a", calls)); history.undo();
    history.execute(new Probe("b", calls)); history.redo();
    assertEquals(List.of("a+", "a-", "b+"), calls);
    assertEquals(1, history.undoCount()); assertEquals(0, history.redoCount());
    }

  @Test @DisplayName("Historik: misslyckad execute bevarar båda stackarna och samma undantag")
  void failedExecute()
    {
    History history = new History();
    List<String> calls = new ArrayList<>();
    history.execute(new Probe("a", calls)); history.execute(new Probe("b", calls)); history.undo();
    Probe bad = new Probe("bad", calls); bad.rejectExecute = true;
    assertSame(bad.failure, assertThrows(IllegalStateException.class, () -> history.execute(bad)));
    assertEquals(1, history.undoCount()); assertEquals(1, history.redoCount());
    history.redo(); history.undo(); history.undo();
    assertEquals(List.of("a+", "b+", "b-", "b+", "b-", "a-"), calls);
    }

  @Test @DisplayName("Historik: misslyckad undo bevarar kommandot överst för nytt försök")
  void failedUndo()
    {
    History history = new History();
    List<String> calls = new ArrayList<>();
    Probe a = new Probe("a", calls);
    history.execute(a); history.execute(new Probe("b", calls)); history.undo();
    a.rejectUndo = true;
    assertSame(a.failure, assertThrows(IllegalStateException.class, history::undo));
    assertEquals(1, history.undoCount()); assertEquals(1, history.redoCount());
    a.rejectUndo = false; history.undo(); history.redo(); history.redo();
    assertEquals(List.of("a+", "b+", "b-", "a-", "a+", "b+"), calls);
    }

  @Test @DisplayName("Historik: misslyckad redo bevarar kommandot överst för nytt försök")
  void failedRedo()
    {
    History history = new History();
    List<String> calls = new ArrayList<>();
    Probe b = new Probe("b", calls);
    history.execute(new Probe("a", calls)); history.execute(b); history.undo();
    b.rejectExecute = true;
    assertSame(b.failure, assertThrows(IllegalStateException.class, history::redo));
    assertEquals(1, history.undoCount()); assertEquals(1, history.redoCount());
    b.rejectExecute = false; history.redo(); history.undo(); history.undo();
    assertEquals(List.of("a+", "b+", "b-", "b+", "b-", "a-"), calls);
    }
  }
