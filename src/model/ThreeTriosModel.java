package model;

import java.awt.*;
import java.io.File;
import java.util.List;

/**
 * Behaviors for a game of ThreeTrios.
 * The game is played by two players who take turns placing cards on a regular grid.
 * The placement of cards on the board initiates battles, where players can win over
 * cards of the other player. The goal of the game is to end with the most cards in
 * total, including both in hand and on board, when the grid has been entirely filled.
 */
public interface ThreeTriosModel {

  // Operations

  /**
   * Starts the game with the options provided in the given config file reader.
   * Cards from the cardDatabase file are always shuffled before the start of the game.
   * @param gridConfig the file that contains the configuration details for the grid.
   *                   It should use the following format where each row contains Cs and Xs
   *                   specifying which cells are holes and which cells can be occupied by cards:
   *                   <br>ROWS COLS
   *                   <br>ROW_0
   *                   <br>ROW_1
   *                   <br>ROW_2
   *                   <br>...
   * @param cardDatabase the file that contains the configuration details for the deck of cards.
   *                     It should use the following format:
   *                     <br>CARD_NAME NORTH SOUTH EAST WEST
   *                     <br>CARD_NAME NORTH SOUTH EAST WEST
   *                     <br>CARD_NAME NORTH SOUTH EAST WEST
   *                     <br>...
   * @throws IllegalStateException if the game has started or the game is over
   * @throws IllegalArgumentException if the given gridConfig and cardDatabase files are not
   *      formatted properly
   * @throws IllegalArgumentException if the initial game state defined in the config files
   *      is not a valid game state meaning that there are not enough cards to fill
   *      the grids and players hands or the number of cells in the grid is not odd
   * @throws IllegalArgumentException if the gridConfig or cardDatabase file is null
   */
  void startGame(File gridConfig, File cardDatabase);

  /**
   * Play the given card from the hand to the chosen grid cell. The card is removed
   * from the hand and placed in the given cell. After the card is placed it will battle
   * against other cards which may result in cards on the grid switching ownership.
   * @param cardIdxInHand a 0-index number representing the card to play from the hand
   * @param row a 0-index number representing the row of the cell to be played to
   * @param col a 0-index number representing the col of the cell to be played to
   * @throws IllegalStateException if the game has not started or the game is over
   * @throws IllegalArgumentException if cardIdxInHand < 0 or >= to the number of cards in hand
   * @throws IllegalArgumentException if row is < 0 or >= to the number of rows in the game grid
   * @throws IllegalArgumentException if col is < 0 or >= to the number of columns in the game grid
   * @throws IllegalStateException if the cell referred to by row and col is already
   *      occupied by a card
   */
  void playToGrid(int cardIdxInHand, int row, int col);

  // Observations

  /**
   * Returns if the game is over as specified by the implementation
   * @return true if the game has ended and false otherwise
   * @throws IllegalStateException if the game has not started
   */
  boolean isGameOver();

  /**
   * Returns the color of the currently winning Player
   * @return the color of the winning player, or null if it is a tie
   * @throws IllegalStateException if the game has not started or the game has not ended
   */
  Color winningPlayer();

  /**
   * Returns a copy of the given players hand in the game
   * @param color the color associated with the player whose hand is to be copied
   * @return a new list containing the cards in the given player's
   *    hand in the same order as in the current state of the game.
   * @throws IllegalStateException if the game has not started
   * @throws IllegalArgumentException if color is null or is not either red or blue
   */
  List<GameCard> getPlayerHand(Color color);

  /**
   * Returns a copy of the game grid
   * @return a copy of the game grid
   * @throws IllegalStateException if the game has not started
   */
  GameGrid getGameGrid();

  /**
   * Returns the number of rows in the game grid.
   * @return the number of rows
   * @throws IllegalStateException if the game has not started
   */
  int getNumGridRows();

  /**
   * Returns the number of columns in the game grid.
   * @return the number of columns
   * @throws IllegalStateException if the game has not started
   */
  int getNumGridCols();

  /**
   * Returns the card at the cell corresponding to the given row and column,
   * or null if there is no card in the given cell.
   * @return the card
   * @throws IllegalStateException if the game has not started
   */
  GameCard getCardAt(int row, int col);

  /**
   * Returns the color of the current player
   * @return color of the current player
   * @throws IllegalStateException if the game has not started
   */
  Color getCurrentPlayer();

  /**
   * Returns the color of the player that currently owns the given card
   * @param card the player's card
   * @return the color of the player
   * @throws IllegalStateException if the game has not started
   * @throws IllegalArgumentException if the given card is null or is not in either
   * of the players hands or not on the grid (meaning the card is not a part of the game)
   */
  Color cardOwner(GameCard card);

  /**
   * Determines whether the grid cell at the given row and column is a hole
   * @param row the row of the cell
   * @param col the row of the column
   * @return true if the cell is a hole, false if not
   * @throws IllegalStateException if the game has not started
   * @throws IllegalArgumentException if the given row and col do not correspond
   *    to a cell in the grid
   */
  boolean isHole(int row, int col);

}
