package model;

import java.util.List;
import java.util.Random;

/**
 * Behaviors for a Card in the game of Three Trios.
 */
public interface Card {

  /**
   * Returns a deck of cards with randomized values
   * @param size the number of cards in the requested deck
   * @return the list of randomized cards
   */
  public List<? extends Card> getRandomDeck(int size);

  /**
   * Returns a deck of cards with randomized values determined by the given rand object
   * @param size the number of cards in the requested deck
   * @param rand the random object used to generate the randomized cards
   * @return the list of randomized cards
   */
  public List<? extends Card> getRandomDeck(int size, Random rand);
}
