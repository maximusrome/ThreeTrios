package model;

/**
 * A rule set interface for determine whether cards should flip.
 */
public interface RuleSet {
  boolean shouldFlip(GameCard cardA, GameCard cardB, int directionIndex);
}
