package model;

import java.util.List;

/**
 * Represents a player in the game of Three Trios.
 * A player has a name, a hand of cards, and can make decisions about moves and plays.
 */
interface Player {

  /**
   * Sets the player's hand to the specified list of cards.
   *
   * @param hand  the list of cards to set as the player's hand.
   * @throws IllegalArgumentException if the specified list of cards is null.
   */
  void setHand(List<GameCard> hand);

  /**
   * Returns the player's current hand of cards.
   *
   * @return the list representing the player's current hand.
   */
  List<GameCard> getHand();

  /**
   * Removes and returns the card from the player's hand at the specified index.
   *
   * @param index  the index of the card to remove.
   * @return the card that was removed from the player's hand.
   * @throws IllegalArgumentException if the index is less than 0 or greater than
   *                                  or equal to the number of cards in the player's hand.
   */
  GameCard removeCardFromHand(int index);

  /**
   * Returns the list of cards the player currently has on the game grid.
   *
   * @return the list of cards on the grid.
   */
  List<GameCard> getCardsOnGrid();
}
