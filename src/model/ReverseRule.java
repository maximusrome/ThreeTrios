package model;

public class ReverseRule implements RuleSet {
  @Override
  public boolean shouldFlip(GameCard cardA, GameCard cardB, int directionIndex) {
    int cardAValue = getCardValue(cardA, directionIndex);
    int cardBValue = getCardValue(cardB, directionIndex);
    return cardAValue < cardBValue;
  }

  private int getCardValue(GameCard card, int directionIndex) {
    switch (directionIndex) {
      case 0: return card.north.getValue();
      case 1: return card.south.getValue();
      case 2: return card.west.getValue();
      case 3: return card.east.getValue();
      default: throw new IllegalArgumentException("Invalid direction index");
    }
  }
}
