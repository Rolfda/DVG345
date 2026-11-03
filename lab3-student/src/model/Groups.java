package model;
import figures.CompositeFigure;
import figures.Figure;
import java.util.ArrayList;
import java.util.List;

/** Gruppoperationer. Identitet och barnens ordning bevaras. */
public final class Groups
  {
  /** Grupperar minst två markerade toppnivåfigurer, annars sker ingen ändring.
   * Barnen återanvänds i dokumentets ritordning. Gruppen ersätter de valda
   * figurerna vid den översta valda figurens plats och blir ensam markerad.
   * Koordinater ändras inte. Dokumentets replace validerar den nya strukturen.
   */
  public static void group(DrawingDocument document, Selection selection)
    {
    throw new UnsupportedOperationException("LABB3: implementera gruppering.");
    }

  /** Ersätter varje markerad toppnivåfigur med dess direkta barn i ritordning.
   * En figur utan barn, även en tom sammansättning, blir kvar på samma plats.
   * Nästlade grupper förblir grupper. Identitet och koordinater bevaras.
   * Ersättningsfigurerna och markerade figurer utan barn blir markerade;
   * övriga figurer ligger kvar. Figuren och dess barnlista ändras inte.
   * Dokumentet ändras med replace först när hela nästa toppnivålista är byggd.
   */
  public static void ungroup(DrawingDocument document, Selection selection)
    {
    throw new UnsupportedOperationException("LABB3: implementera uppdelning.");
    }
  }
