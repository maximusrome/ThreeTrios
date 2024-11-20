package player;

import model.PlayerColor;
import model.ThreeTriosModel;
import view.PlayerActions;

/**
 * Represents a player in the game of Three Trios.
 * A player has a name, a hand of cards, and can make decisions about moves and plays.
 */
public interface Player {

  /**
   * Returns the color of this player.
   * @return the player's color
   */
  PlayerColor getColor();

  /**
   * Plays a card to the given model's grid by utilizing a strategy.
   * @param model the model being played to
   */
  void play(ThreeTriosModel model);

  /**
   * Adds player action listeners to this.
   * @param features the listeners
   */
  void addFeaturesListener(PlayerActions features);

}
