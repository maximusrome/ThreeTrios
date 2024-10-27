package player;

import model.GameCard;
import model.GameGrid;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Represents a human player in the game of Three Trios.
 * The human player provides input to choose cards and make moves.
 */
public class HumanPlayer implements Player {
  private final Color color;
  private final List<GameCard> hand;
  private final Scanner scanner;

  /**
   * Creates a new human player with a given name and hand of cards.
   * @param color the name of the player
   */
  public HumanPlayer(Color color) {
    if (color == null) {
      throw new IllegalArgumentException("Name or hand cannot be null");
    }
    this.hand = new ArrayList<GameCard>();
    this.color = color;
    this.scanner = new Scanner(System.in);
  }

  @Override
  public void setHand(List<GameCard> hand) {
    if (hand == null) {
      throw new IllegalArgumentException("Hand cannot be null");
    }
    this.hand.addAll(hand);
  }

  @Override
  public Color getColor() {
    return color;
  }

  @Override
  public List<GameCard> getHand() {
    return hand;
  }

  @Override
  public int chooseCardIndex() {
    System.out.println(color + ", choose a card to play (0-" + (hand.size() - 1) + "): ");
    int cardIndex = scanner.nextInt();
    if (cardIndex < 0 || cardIndex >= hand.size()) {
      throw new IllegalArgumentException("Invalid card index.");
    }
    return cardIndex;
  }

  @Override
  public int[] chooseMove(GameGrid grid) {
    System.out.println(color + ", choose row and column to place the card: ");
    int row = scanner.nextInt();
    int col = scanner.nextInt();
    if (row < 0 || col < 0 || row >= grid.getRowCount() || col >= grid.getColCount()) {
      throw new IllegalArgumentException("Invalid row or column.");
    }
    return new int[]{row, col};
  }

  @Override
  public GameCard removeCard(int index) {
    return hand.remove(index);
  }

  @Override
  public void addCard(GameCard card) {
    hand.add(card);
  }

  @Override
  public boolean hasNoCards() {
    return hand.isEmpty();
  }
}
