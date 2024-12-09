package model;

import java.util.List;

public class CompositeRule implements RuleSet {
  private final List<RuleSet> rules;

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
