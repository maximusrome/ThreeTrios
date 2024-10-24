package player;

import model.GameCard;
import model.GameGrid;
import java.util.List;
import java.util.Scanner;

/**
 * Represents a human player in the game of Three Trios.
 * The human player provides input to choose cards and make moves.
 */
public class HumanPlayer implements Player {
  private final String name;
  private final List<GameCard> hand;
  private final Scanner scanner;

  /**
   * Creates a new human player with a given name and hand of cards.
   * @param name the name of the player
   * @param hand the initial hand of cards
   */
  public HumanPlayer(String name, List<GameCard> hand) {
    if (name == null || hand == null) {
      throw new IllegalArgumentException("Name or hand cannot be null");
    }
    this.name = name;
    this.hand = hand;
    this.scanner = new Scanner(System.in);
  }

  @Override
  public String getName() {
    return name;
  }

  @Override
  public List<GameCard> getHand() {
    return hand;
  }

  @Override
  public int chooseCardIndex() {
    System.out.println(name + ", choose a card to play (0-" + (hand.size() - 1) + "): ");
    int cardIndex = scanner.nextInt();
    if (cardIndex < 0 || cardIndex >= hand.size()) {
      throw new IllegalArgumentException("Invalid card index.");
    }
    return cardIndex;
  }

  @Override
  public int[] chooseMove(GameGrid grid) {
    System.out.println(name + ", choose row and column to place the card: ");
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
