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
   */
  public void setHand(List<GameCard> hand);

  /**
   * Gets the color of the player (e.g., "Red", "Blue").
   * @return the name of the player
   */
  Color getColor();

  /**
   * Gets the current hand of cards the player holds.
   * @return the player's current hand
   */
  List<GameCard> getHand();

  /**
   * Allows the player to choose a card from their hand.
   * This method would likely be different for human players (e.g., user input) and AI players (e.g., an algorithm).
   * @return the index of the card to play from the hand
   */
  int chooseCardIndex();

  /**
   * Allows the player to choose the row and column where they will place a card.
   * This method would likely be different for human players (e.g., user input) and AI players (e.g., an algorithm).
   * @param grid the current state of the game grid
   * @return an int array where the first element is the row and the second is the column
   */
  int[] chooseMove(GameGrid grid);

  /**
   * Removes the card from the player's hand at the given index.
   * @param index the index of the card to remove
   * @return the card that was removed
   */
  GameCard removeCard(int index);

  /**
   * Adds a card to the player's hand.
   * @param card the card to add
   */
  void addCard(GameCard card);

  /**
   * Checks if the player has no more cards left.
   * @return true if the player has no more cards
   */
  boolean hasNoCards();
}
