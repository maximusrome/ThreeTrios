package strategy;

/**
 * Represents a position in a game grid with a row and column.
 */
public class Posn {
  public final int row;
  public final int col;

  /**
   * Constructs a position with the given row and col.
   * @param row the row of the position
   * @param col the column of the position
   */
  public Posn(int row, int col) {
    this.row = row;
    this.col = col;
  }
}
