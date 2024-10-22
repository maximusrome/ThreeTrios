package model;

/**
 * Representation of a card in the game of Three Trios that has
 * four values: north, south, east, and west. These values
 * correspond to their positioning on the card
 */
final class GameCard implements Card {
  private static int nextId = 1;
  // INVARIANT: cardId is always unique amongst all other cards
  final int cardId;
  final CardValue north;
  final CardValue south;
  final CardValue east;
  final CardValue west;

  // Produces a GameCard with an auto-incremented id, and the given north, south, east,
  // and west values. Throws an IllegalArgumentException if any of the given CardValues are null
  GameCard(int cardId, CardValue north, CardValue south, CardValue east, CardValue west) {
    if (north == null || south == null || east == null || west == null) {
      throw new IllegalArgumentException("North, south, east, or west are null");
    }
    this.cardId = nextId++;
    this.north = north;
    this.south = south;
    this.east = east;
    this.west = west;
  }

  @Override
  public String toString() {
    return this.north.getAbbrev() + "\n"
            + this.south.getAbbrev() + "\n"
            + this.east.getAbbrev() + "\n"
            + this.west.getAbbrev() + "\n";
  }
}
