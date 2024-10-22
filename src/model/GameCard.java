package model;

/**
 * Representation of a card in the game of Three Trios that has
 * four values: north, south, east, and west. These values
 * correspond to their positioning on the card
 */
final class GameCard implements Card {
  private int cardId;
  private CardValue north;
  private CardValue south;
  private CardValue east;
  private CardValue west;

  GameCard(int cardId, CardValue north, CardValue south, CardValue east, CardValue west) {
    this.cardId = cardId;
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
