package player;

import model.ThreeTriosModel;
import strategy.Move;
import strategy.PromptUser;
import strategy.GridMoveStrategy;

/**
 * Represents a human player in the game of Three Trios.
 * The human player provides input to choose cards and make moves.
 */
public class HumanPlayer implements Player {
  private GridMoveStrategy strategy;

  /**
   * Constructs a HumanPlayer.
   */
  public HumanPlayer() {
    this.strategy = new PromptUser();
  }

  @Override
  public Move play(ThreeTriosModel model) {
    return strategy.chooseMove(model);
  }

}
