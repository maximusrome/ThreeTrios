package controller.player;

import model.PlayerColor;
import model.ThreeTriosModel;
import strategy.Move;

/**
 * Represents a player in the game of Three Trios.
 * A player has a name, a hand of cards, and can make decisions about moves and plays.
 */
public interface Player {

  /**
   * Determines the row and column for the player to play.
   * @param model the model of the game
   * @return a Posn with fields for row and column
   */
  Move play(ThreeTriosModel model);

  PlayerColor getPlayerColor();
}
