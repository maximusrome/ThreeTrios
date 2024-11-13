package controller.player;

import model.PlayerColor;
import model.ThreeTriosModel;
import strategy.Move;
import strategy.PromptUser;
import strategy.GridMoveStrategy;

/**
 * Represents a human player in the game of Three Trios.
 * The human player provides input to choose cards and make moves.
 */
public class HumanPlayer implements Player {
  private final PlayerColor color;
  private GridMoveStrategy strategy;

  /**
   * Constructs a HumanPlayer with the given color.
   * @param color the color of the player
   */
  public HumanPlayer(PlayerColor color) {
    this.color = color;
    this.strategy = new PromptUser();
  }

  @Override
  public Move play(ThreeTriosModel model) {
    return strategy.chooseMove(model);
  }

  @Override
  public PlayerColor getPlayerColor() {
    return this.color;
  }
}
