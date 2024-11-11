package strategy;

import model.ThreeTriosModel;

/**
 * A Strategy interface for choosing where to play next for the current player
 */
public interface RowColStrategy {

  /**
   * Through some mechanism, determines a position on the grid to play to.
   * @param model the model that the position refers to
   * @return a Posn representing the chosen position
   */
  Posn choosePosn(ThreeTriosModel model);
}
