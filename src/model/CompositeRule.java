package model;

import java.util.List;

/**
 * A class representing an arbitrary number of rules.
 */
public class CompositeRule implements RuleSet {
  private final List<RuleSet> rules;

  /**
   * Constructs a composite rule object with the given rules.
   * @param rules the rules
   */
  public CompositeRule(List<RuleSet> rules) {
    this.rules = rules;
  }

  @Override
  public boolean shouldFlip(GameCard cardA, GameCard cardB, int directionIndex) {
    for (RuleSet rule : rules) {
      if (rule.shouldFlip(cardA, cardB, directionIndex)) {
        return true;
      }
    }
    return false;
  }
}
