package model;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Represents a human player in the game of Three Trios.
 * The human player provides input to choose cards and make moves.
 */
class HumanPlayer implements Player {
  private final List<GameCard> hand;
  private final List<GameCard> cardsOnGrid;

  /**
   * Creates a new human player with a given color.
   */
  public HumanPlayer() {
    this.hand = new ArrayList<GameCard>();
    this.cardsOnGrid = new ArrayList<GameCard>();
  }

  @Override
  public void setHand(List<GameCard> hand) {
    if (hand == null) {
      throw new IllegalArgumentException("Hand cannot be null");
    }
    this.hand.addAll(hand);
  }

  @Override
  public List<GameCard> getHand() {
    List<GameCard> copy = new ArrayList<GameCard>();
    for (GameCard card : hand) {
      copy.add(card);
    }
    return copy;
  }

  @Override
  public List<GameCard> getCardsOnGrid() {
    return cardsOnGrid;
  }

  @Override
  public GameCard removeCardFromHand(int index) {
    try {
      return hand.remove(index);
    } catch (IndexOutOfBoundsException e) {
      throw new IllegalArgumentException(
              "The given index is not associated with a card in the player's hand");
    }
  }

}
