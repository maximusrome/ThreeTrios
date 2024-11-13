package strategy;

import model.ThreeTriosModel;

/**
 * A Strategy interface for choosing where to play next for the current player.
 */
public interface GridMoveStrategy {

  /**
   * Through some mechanism, determines a position on the grid to play to.
   * @param model the model that the position refers to
   * @return the chosen move
   */
  Move chooseMove(ThreeTriosModel model);
}
