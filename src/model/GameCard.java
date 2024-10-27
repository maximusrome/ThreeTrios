package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Representation of a card in the game of Three Trios that has
 * four values: north, south, east, and west. These values
 * correspond to their positioning on the card
 */
public final class GameCard implements Card {
  final String cardName;
  final CardValue north;
  final CardValue south;
  final CardValue east;
  final CardValue west;

  // Produces a GameCard with a name, and the given north, south, east,
  // and west values. Throws an IllegalArgumentException if any of the given CardValues or the name
  // is null
  GameCard(String cardName, CardValue north, CardValue south, CardValue east, CardValue west) {
    if (cardName == null || north == null || south == null || east == null || west == null) {
      throw new IllegalArgumentException("North, south, east, or west are null");
    }
    this.cardName = cardName;
    this.north = north;
    this.south = south;
    this.east = east;
    this.west = west;
  }

  /**
   * Prints the four values for each card.
   * The String produced follows this format:
   * cardName north south east west
   * @return a String representation of the card
   */
  public String toString() {
    return this.cardName + " "
            + this.north.getAbbrev() + " "
            + this.south.getAbbrev() + " "
            + this.east.getAbbrev() + " "
            + this.west.getAbbrev();
  }

  @Override
  public List<GameCard> getRandomDeck(int size) {
    Random rand = new Random();
    List<GameCard> deck = new ArrayList<GameCard>();
    for (int length = 0; length < size; length++) {
      deck.add(new GameCard("length",
              CardValue.getByValue(rand.nextInt(10) + 1),
              CardValue.getByValue(rand.nextInt(10) + 1),
              CardValue.getByValue(rand.nextInt(10) + 1),
              CardValue.getByValue(rand.nextInt(10) + 1)));
    }
    return deck;
  }

  @Override
  public List<GameCard> getRandomDeck(int size, Random rand) {
    List<GameCard> deck = new ArrayList<GameCard>();
    for (int length = 0; length < size; length++) {
      deck.add(new GameCard("length",
              CardValue.getByValue(rand.nextInt(10) + 1),
              CardValue.getByValue(rand.nextInt(10) + 1),
              CardValue.getByValue(rand.nextInt(10) + 1),
              CardValue.getByValue(rand.nextInt(10) + 1)));
    }
  return deck;
  }

}
