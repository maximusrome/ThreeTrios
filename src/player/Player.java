package player;

import model.GameCard;
import model.GameGrid;

import java.awt.*;
import java.util.List;

/**
 * Represents a player in the game of Three Trios.
 * A player has a name, a hand of cards, and can make decisions about moves and plays.
 */
public interface Player {

  /**
   * Sets the hand of the Player to the given list of cards
   * @param hand the given list of cards
   * @throws IllegalArgumentException if the given list of cards is null
   */
  public void setHand(List<GameCard> hand);

  /**
   * Gets the color of the player (either Red or Blue).
   * @return the name of the player
   */
  Color getColor();

  /**
   * Gets the current hand of cards the player holds.
   * @return the player's current hand
   */
  List<GameCard> getHand();

  /**
   * Returns an integer that represents a card index in the player's hand.
   * The return value might be determined differently for human players (e.g., user input)
   * and AI players (e.g., an algorithm).
   * @return the index of the card to play from the hand
   */
  int chooseCardIndex();

  /**
   * Returns an integer array that includes a row and column representing a cell in the game grid.
   * This return value might be determined differently for human players (e.g., user input)
   * and AI players (e.g., an algorithm).
   * @param grid the current state of the game grid
   * @return an int array where the first element is the row and the second is the column
   */
  int[] chooseMove(GameGrid grid);

  /**
   * Removes the card from the player's hand at the given index.
   * @param index the index of the card to remove
   * @return the card that was removed
   * @throws IllegalArgumentException if the given index is less than 0 or greater than
   * or equal to the number of cards in the Player's hand
   */
  GameCard removeCardFromHand(int index);

  /**
   * Checks if the player has no more cards left.
   * @return true if the player has no more cards and false otherwise
   */
  boolean hasNoCards();
}
