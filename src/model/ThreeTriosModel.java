package model;

import java.awt.Color;
import java.io.File;
import java.util.List;

/**
 * Behaviors for a game of ThreeTrios.
 * The game is played by two players who take turns placing cards on a regular grid.
 * The placement of cards on the board initiates battles, where players can win over
 * cards of the other player. The goal of the game is to end with the most cards in
 * total, including both in hand and on board, when the grid has been entirely filled.
 */
public interface ThreeTriosModel extends ReadOnlyThreeTriosModel {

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

}
