package strategy;

import model.ThreeTriosModel;

/**
 * A strategy for selecting a move that chooses the uppermost leftmost available position
 * and the card at index 0 in the current player's hand
 */
public class UpperMostLeftMost implements GridMoveStrategy {

  @Override
  public Move chooseMove(ThreeTriosModel model) {
    int numRows = model.getNumGridRows() - 1;
    int numCols = model.getNumGridCols() - 1;
    for (int row = 0; row < numRows; row++) {
      for (int col = 0; col < numCols; col++) {
        if (model.isValidMove(0, row, col)) {
          return new Move(0, row, col);
        }
      }
    }
    return null;
  }
}
