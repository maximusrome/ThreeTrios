package strategy;

import java.util.List;

import model.GameCard;
import model.ThreeTriosModel;

/**
 * A Strategy for selecting the first open corner and then determining which card
 * is hardest to flip in that corner. Corners are evaluated in this order:
 * top-left, top-right, bottom-left, bottom-right
 */
public class PlayToCorner implements GridMoveStrategy {

  @Override
  public Move chooseMove(ThreeTriosModel model) {
    int lastRow = model.getNumGridRows() - 1;
    int lastCol = model.getNumGridCols() - 1;
    if (model.isValidMove(0, 0, 0)) {
      return pickCard(0, 0, model, "top-left");
    } else if (model.isValidMove(0, 0, lastCol)) {
      return pickCard(0, lastCol, model, "top-right");
    } else if (model.isValidMove(0, lastRow, 0)) {
      return pickCard(lastRow, 0, model, "bottom-left");
    } else if (model.isValidMove(0, lastRow, lastCol)) {
      return pickCard(lastRow, lastCol, model, "bottom-right");
    } else {
      return new UpperMostLeftMost().chooseMove(model);
    }
  }

  private Move pickCard(int row, int col, ThreeTriosModel model, String corner) {
    int highestCombinedVal = 0;
    int bestCardIdx = 0;
    List<GameCard> hand = model.getPlayerHand(model.getCurrentPlayer());
    for (int cardIdx = 0; cardIdx < hand.size(); cardIdx++) {
      System.out.println("Card + val: " + cardIdx + " " + addVals(hand.get(cardIdx), corner));
      if (addVals(hand.get(cardIdx), corner) > highestCombinedVal) {
        System.out.println("Changed highestVal to: " + addVals(hand.get(cardIdx), corner));
        highestCombinedVal = addVals(hand.get(cardIdx), corner);
        bestCardIdx = cardIdx;
      }
    }
    return new Move(bestCardIdx, row, col);
  }

  private int addVals(GameCard card, String corner) {
    switch(corner) {
      case "top-left":
        System.out.println("Card vals, east then south: " + card.east.getValue() + " " + card.south.getValue());
        return card.east.getValue() + card.south.getValue();
      case "top-right":
        return card.west.getValue() + card.south.getValue();
      case "bottom-left":
        return card.east.getValue() + card.north.getValue();
      case "bottom-right":
        return card.west.getValue() + card.north.getValue();
      default: return 20;
    }
  }

}
