package model;

import model.GameCard;
import model.GameGrid;

import java.awt.*;
import java.util.List;

/**
 * Represents a player in the game of Three Trios.
 * A player has a name, a hand of cards, and can make decisions about moves and plays.
 */
interface Player {

  /**
   * Sets the hand of the Player to the given list of cards
   * @param hand the given list of cards
   * @throws IllegalArgumentException if the given list of cards is null
   */
  void setHand(List<GameCard> hand);

  /**
   * Gets the current hand of cards the player holds.
   * @return the player's current hand
   */
  List<GameCard> getHand();

  /**
   * Removes the card from the player's hand at the given index.
   * @param index the index of the card to remove
   * @return the card that was removed
   * @throws IllegalArgumentException if the given index is less than 0 or greater than
   * or equal to the number of cards in the Player's hand
   */
  GameCard removeCardFromHand(int index);

  List<GameCard> getCardsOnGrid();
}
