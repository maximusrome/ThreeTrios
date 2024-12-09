package model;

/**
 * A reverse rule class where lower values win over higher values instead of the other way around.
 */
public class ReverseRule implements RuleSet {
  @Override
  public boolean shouldFlip(GameCard cardA, GameCard cardB, int directionIndex) {
    int cardAValue = getCardValue(cardA, directionIndex);
    int cardBValue = getOppositeDirectionValue(cardB, directionIndex);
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

  private int getOppositeDirectionValue(GameCard card, int directionIndex) {
    switch (directionIndex) {
      case 0: return card.south.getValue();  // North direction, compare with South
      case 1: return card.north.getValue();  // South direction, compare with North
      case 2: return card.east.getValue();   // West direction, compare with East
      case 3: return card.west.getValue();   // East direction, compare with West
      default: throw new IllegalArgumentException("Invalid direction index");
    }
  }
}
