package controller.player;

import model.PlayerColor;
import model.ThreeTriosModel;

/**
 * Represents a player in the game of Three Trios.
 * A player has a name, a hand of cards, and can make decisions about moves and plays.
 */
public interface Player {

  /**
   * Determines the row and column for the player to play
   * @param model the model of the game
   * @return an int array with a size of 2 where the first element in the array
   * is the row and the second is the column
   */
  int[] play(ThreeTriosModel model);
  PlayerColor getPlayerColor();
}
