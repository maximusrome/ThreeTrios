package mocks;

import java.util.List;

import model.CellType;
import model.ClassicThreeTriosModel;

/**
 * A mock ThreeTrios model with a howManyFlips method that returns false values.
 */
public class LiarFlipsModelMock extends ClassicThreeTriosModel {

  public LiarFlipsModelMock(CellType[][] gridCells, List<String> cards) {
    super(gridCells, cards);
  }

  @Override
  public int howManyFlips(int cardIdxInHand, int row, int col) {
    if (row >= 1 && col >= 1) {
      return 5;
    } else {
      return 0;
    }
  }
}
