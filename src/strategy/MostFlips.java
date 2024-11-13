package strategy;

import model.PlayerColor;
import model.ThreeTriosModel;

/**
 * A Strategy that picks the move that will flip the most cards.
 */
public class MostFlips implements GridMoveStrategy {

  @Override
  public Move chooseMove(ThreeTriosModel model) {
    int numRows = model.getNumGridRows();
    int numCols = model.getNumGridCols();
    int handLength = model.getPlayerHand(model.getCurrentPlayer()).size();
    Move bestMove = new Move(0, 0, 0);
    int highestNumFlips;
    boolean firstMoveValid;
    try {
      model.howManyFlips(bestMove.cardIdxInHand, bestMove.row, bestMove.col);
      firstMoveValid = true;
    } catch (IllegalArgumentException | IllegalStateException e) {
      firstMoveValid = false;
    }
    if (firstMoveValid) {
      highestNumFlips = 0;
    } else {
      highestNumFlips = -1;
    }
    for (int row = 0; row < numRows; row++) {
      for (int col = 0; col < numCols; col++) {
        for (int idxInHand = 0; idxInHand < handLength; idxInHand++) {
          int numFlips;
          try {
            numFlips = model.howManyFlips(idxInHand, row, col);
          } catch (IllegalArgumentException | IllegalStateException e) {
            numFlips = -1;
          }
          if (numFlips > highestNumFlips) {
            highestNumFlips = numFlips;
            bestMove = new Move(idxInHand, row, col);
          }
        }
      }
    }
    if (highestNumFlips > -1) {
      return bestMove;
    }
    return null;
  }
}
