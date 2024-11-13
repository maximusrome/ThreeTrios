package strategy;

import java.util.Objects;

/**
 * Represents the information necessary to play to the grid in a game of ThreeTrios.
 */
public class Move {
  public final int cardIdxInHand;
  public final int row;
  public final int col;

  /**
   * Constructs a move with the given card index, row, and column.
   * @param cardIdxInHand the index of the card in hand to be played
   * @param row the row of the position
   * @param col the column of the position
   */
  public Move(int cardIdxInHand, int row, int col) {
    this.cardIdxInHand = cardIdxInHand;
    this.row = row;
    this.col = col;
  }

  @Override
  public boolean equals(Object obj) {
    if (!(obj instanceof Move)) {
      return false;
    }
    Move other = (Move) obj;
    return this.cardIdxInHand == other.cardIdxInHand
            && this.row == other.row
            && this.col == other.col;
  }

  @Override
  public int hashCode() {
    return Objects.hash(cardIdxInHand, row, col);
  }
}
