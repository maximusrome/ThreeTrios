package model;

public interface RuleSet {
  boolean shouldFlip(GameCard cardA, GameCard cardB, int directionIndex);
}
