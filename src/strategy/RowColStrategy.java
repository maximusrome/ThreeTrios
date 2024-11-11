package strategy;

import model.ThreeTriosModel;

/**
 * A Strategy interface for choosing where to play next for the current player
 */
public interface RowColStrategy {
  int[] chooseRowCol(ThreeTriosModel model);
}
