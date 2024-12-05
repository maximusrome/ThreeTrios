package model;

import java.util.List;

/**
 * A variant of the Three Trios model implementing custom rules for card flipping.
 * Supports the Reverse rule and Fallen Ace rule, which can be applied individually
 * or together.
 */
public class VariantThreeTriosModel extends ClassicThreeTriosModel {
  private final RuleSet ruleSet;

  /**
   * Constructs a VariantThreeTriosModel with a given rule set.
   *
   * @param gridCells a 2D array of cell types used to construct the grid
   * @param cards the list of cards used to populate the game
   * @param ruleSet the custom rule set for this model
   */
  public VariantThreeTriosModel(CellType[][] gridCells, List<String> cards, RuleSet ruleSet) {
    super(gridCells, cards);
    if (ruleSet == null) {
      throw new IllegalArgumentException("Rule set cannot be null");
    }
    this.ruleSet = ruleSet;
    System.out.println("VariantThreeTriosModel constructor called.");
  }

  protected int handleBattle(GameGrid gridToBattle,
                             List<GameCard> currentPlayerHand,
                             List<GameCard> currentPlayerCardsOnGrid,
                             List<GameCard> opponentCardsOnGrid,
                             GameCard placedCard, int row, int col) {
    System.out.println("Variant handleBattle called.");
    int numFlips = 0;
    int[][] directions = {
            {-1, 0}, // North
            {1, 0},  // South
            {0, -1}, // West
            {0, 1}   // East
    };

    for (int i = 0; i < directions.length; i++) {
      int newRow = row + directions[i][0];
      int newCol = col + directions[i][1];

      if (newRow >= 0 && newRow < gridToBattle.getRowCount()
              && newCol >= 0 && newCol < gridToBattle.getColCount()) {
        GameCard adjacentCard = gridToBattle.getCard(newRow, newCol);

        // Check for opponent's card and apply the custom rule
        if (adjacentCard != null
                && !currentPlayerCardsOnGrid.contains(adjacentCard)) {
          if (ruleSet.shouldFlip(placedCard, adjacentCard, i)) {
            currentPlayerCardsOnGrid.add(opponentCardsOnGrid.remove(opponentCardsOnGrid.indexOf(adjacentCard)));
            numFlips++;
            numFlips += handleBattle(gridToBattle, currentPlayerHand, currentPlayerCardsOnGrid,
                    opponentCardsOnGrid, adjacentCard, newRow, newCol);
          }
        }
      }
    }
    return numFlips;
  }
}
