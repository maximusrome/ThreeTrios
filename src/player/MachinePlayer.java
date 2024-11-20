package player;

import model.PlayerColor;
import model.ThreeTriosModel;
import strategy.GridMoveStrategy;
import strategy.Move;
import view.PlayerActions;

/**
 * Represents a machine player of ThreeTrios that utilizes a specified strategy.
 * to make moves.
 */
public class MachinePlayer implements Player {
  private final GridMoveStrategy strategy;
  private final PlayerColor color;
  private PlayerActions features;

  /**
   * Creates a MachinePlayer with the given color and strategy.
   * @param strategy the strategy with which this player makes its moves
   */
  public MachinePlayer(GridMoveStrategy strategy, PlayerColor color) {
    this.strategy = strategy;
    this.color = color;
  }

  @Override
  public PlayerColor getColor() {
    return color;
  }

  @Override
  public void play(ThreeTriosModel model) {
    Move move = strategy.chooseMove(model);
    features.currentPlayerMakeMove(move.cardIdxInHand, move.row, move.col);
  }

  @Override
  public void addFeaturesListener(PlayerActions features) {
    this.features = features;
  }

}
