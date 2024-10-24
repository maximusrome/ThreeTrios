package model;

import java.io.File;
import java.io.FileReader;
import java.util.List;
import player.Player;

/**
 * Behaviors for a game of ThreeTrios.
 * The game is played by two players who take turns placing cards on a regular grid.
 * The placement of cards on the board initiates battles, where players can win over
 * cards of the other player. The goal of the game is to end with the most cards in
 * total, including both in hand and on board, when the grid has been entirely filled.
 */
public interface ThreeTriosModel<C extends Card> {

  /**
   * Starts the game with the options provided in the given config file reader.
   * @param gridConfig the file that contains the configuration details for the grid
   * @param cardDatabase the file that contains the configuration details for the deck of cards
   * @throws IllegalStateException if the game has started or the game is over
   * @throws IllegalArgumentException if the given gridConfig and cardDatabase files are not
   *      formatted properly
   * @throws IllegalArgumentException if the gridConfig or cardDatabase file is null
   */
  void startGame(File gridConfig, File cardDatabase);

  /**
   * Play the given card from the hand to the chosen grid cell. The card is removed
   * from the hand and placed in the given cell.
   * @param player the player whose card is being played
   * @param cardIdxInHand a 0-index number representing the card to play from the hand
   * @param row a 0-index number representing the row of the cell to be played to
   * @param col a 0-index number representing the col of the cell to be played to
   * @throws IllegalStateException if the game has not started or the game is over
   * @throws IllegalArgumentException if player is null
   * @throws IllegalArgumentException if cardIdxInHand < 0 or greater than/equal to
   *      the number of cards in hand
   * @throws IllegalArgumentException if row is < 0 or greater than/equal to the number
   *      of rows in the game grid
   * @throws IllegalArgumentException if col is < 0 or greater than/equal to the number
   *      of columns in the game grid
   * @throws IllegalStateException if the cell referred to by row and col is already
   *      occupied by a card
   */
  void playToGrid(Player player, int cardIdxInHand, int row, int col);

  /**
   * Returns if the game is over as specified by the implementation
   * @return true if the game has ended and false otherwise
   * @throws IllegalStateException if the game has not started
   */
  boolean isGameOver();

  /**
   * Returns the currently winning player.Player, or null if the two players are tied
   * @return the winning player.Player, or null
   * @throws IllegalStateException if the game has not started
   */
  Player winningPlayer();

  /**
   * Returns a copy of the given players hand in the game
   * @param player the player whose hand is being copied
   * @return a new list containing the cards in the given player's
   *    hand in the same order as in the current state of the game.
   * @throws IllegalStateException if the game has not started
   */
  List<GameCard> getPlayerHand(Player player);

  /**
   * Returns a copy of the game grid
   * @return a new 2-dimensional array containing the state of each cell
   *    in the game grid.
   * @throws IllegalStateException if the game has not started
   */
  GameCard[][] getGameGrid();

}
