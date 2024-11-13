package strategy;

import java.util.List;

import model.GameCard;
import model.ThreeTriosModel;

public class PlayToCorner implements GridMoveStrategy {

  @Override
  public Move chooseMove(ThreeTriosModel model) {
    if (model.isValidMove(0, 0, 0)) {
      return pickCard(0, 0, model, "top-left");
    } else if (model.isValidMove(0, 0, model.getNumGridCols() - 1)) {
      return pickCard(0, model.getNumGridCols() - 1, model, "top-right");
    } else if (model.isValidMove(0, model.getNumGridRows() - 1, 0)) {
      return pickCard(model.getNumGridRows() - 1, 0, model, "bottom-left");
    } else {
      return pickCard(model.getNumGridRows() - 1, model.getNumGridCols() - 1, model, "bottom-right");
    }
  }

  private Move pickCard(int row, int col, ThreeTriosModel model, String corner) {
    int lowestCombinedVal = 20;
    int bestCardIdx = 0;
    List<GameCard> hand = model.getPlayerHand(model.getCurrentPlayer());
    for (int cardIdx = 0; cardIdx < hand.size(); cardIdx++) {
      if (addVals(hand.get(cardIdx), corner) < lowestCombinedVal) {
        lowestCombinedVal = addVals(hand.get(cardIdx), corner);
        bestCardIdx = cardIdx;
      }
    }
    return new Move(bestCardIdx, row, col);
  }

  private int addVals(GameCard card, String corner) {
    switch(corner) {
      case "top-left":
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
