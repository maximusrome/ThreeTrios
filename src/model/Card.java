package model;

/**
 * Behaviors for a Card in the game of Three Trios.
 */
public interface Card {

  /**
   * Prints the four values for each card.
   * Each value is printed on a new line in the
   * following order: north, south, east, west.
   * @return a four line representation of the card
   */
  String toString();
}
