package model;

/**
 * A rule class representing the fallen ace rule that allows a 1 to beat an A.
 */
public class FallenAceRule implements RuleSet {
  private final boolean reverseActive;

  /**
   * Constructs a fallen ace rule.
   * @param reverseActive true if the reverse rule is in effect, false otherwise
   */
  public FallenAceRule(boolean reverseActive) {
    this.reverseActive = reverseActive;
  }

  @Override
  public boolean shouldFlip(GameCard cardA, GameCard cardB, int directionIndex) {
    int cardAValue = getCardValue(cardA, directionIndex);
    int cardBValue = getOppositeDirectionValue(cardB, directionIndex);

    // Fallen Ace rule: A 1 can beat a 10, with respect to ReverseRule being active
    if ((cardAValue == 1 && cardBValue == 10) ||
            (reverseActive && cardAValue == 10 && cardBValue == 1)) {
      return true; // 1 beats 10
    }

    // Handle flipping logic based on whether ReverseRule is active
    if (reverseActive) {
      return cardAValue < cardBValue; // Reverse logic: lower card wins
    } else {
      return cardAValue > cardBValue; // Default logic: higher card wins
    }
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
