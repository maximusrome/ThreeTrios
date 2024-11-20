package player;

import model.PlayerColor;
import model.ThreeTriosModel;
import view.PlayerActions;

/**
 * Represents a human player in the game of Three Trios.
 * The human player provides input to choose cards and make moves.
 */
public class HumanPlayer implements Player {
  private final PlayerColor color;

  /**
   * Constructs a HumanPlayer.
   */
  public HumanPlayer(PlayerColor color) {
    this.color = color;
  }

  @Override
  public PlayerColor getColor() {
    return color;
  }

  @Override
  public void play(ThreeTriosModel model) {
    // don't want to do anything here because the human player's move
    // will be determined by the GUI
  }

  @Override
  public void addFeaturesListener(PlayerActions features) {
    // Human player does not need to notify listeners, that's the view job!
  }

}
