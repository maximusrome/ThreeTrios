package player;

import model.ThreeTriosModel;
import strategy.GridMoveStrategy;
import strategy.Move;

/**
 * Represents a machine player of ThreeTrios that utilizes a specified strategy.
 * to make moves.
 */
public class MachinePlayer implements Player {
  private final GridMoveStrategy strategy;

  /**
   * Creates a MachinePlayer with the given color and strategy.
   * @param strategy the strategy with which this player makes its moves
   */
  public MachinePlayer(GridMoveStrategy strategy) {
    this.strategy = strategy;
  }

  @Override
  public Move play(ThreeTriosModel model) {
    return strategy.chooseMove(model);
  }

}
