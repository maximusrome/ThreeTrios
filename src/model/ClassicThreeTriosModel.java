package model;

import player.Player;
import player.HumanPlayer;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ClassicThreeTriosModel implements ThreeTriosModel<GameCard> {
  private GameGrid grid;
  private Player player1;
  private Player player2;
  private List<GameCard> player1Cards;
  private List<GameCard> player2Cards;
  private boolean gameStarted;
  private boolean gameOver;

  public ClassicThreeTriosModel() {
    this.gameStarted = false;
    this.gameOver = false;
  }

  @Override
  public void startGame(File gridConfig, File cardDatabase) {
    if (gridConfig == null || cardDatabase == null) {
      throw new IllegalArgumentException("Config files cannot be null");
    }
    if (gameStarted) {
      throw new IllegalStateException("The game has already started.");
    }

    // Read the grid configuration and card database
    GameGrid gameGrid;
    List<GameCard> deck;

    try {
      gameGrid = ConfigReader.readGridConfig(gridConfig);
      deck = ConfigReader.readCardDatabase(cardDatabase);
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException("Error in configuration file: " + e.getMessage());
    }

    this.grid = gameGrid;

    // Ensure enough cards to fill the grid and players' hands
    int cardCells = grid.countOccupiableCells();
    int requiredCards = cardCells + 1;
    if (deck.size() < requiredCards) {
      throw new IllegalArgumentException("Not enough cards to fill the grid and players' hands.");
    }

    // Shuffle and deal cards to players
    Collections.shuffle(deck);
    int handSize = requiredCards / 2;
    List<GameCard> p1Hand = new ArrayList<>(deck.subList(0, handSize));
    List<GameCard> p2Hand = new ArrayList<>(deck.subList(handSize, requiredCards));

    this.player1 = new HumanPlayer("Player 1", p1Hand);
    this.player2 = new HumanPlayer("Player 2", p2Hand);
    this.gameStarted = true;
    this.gameOver = false;
  }

  @Override
  public void playToGrid(Player player, int cardIdxInHand, int row, int col) {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started.");
    }
    if (gameOver) {
      throw new IllegalStateException("Game is over.");
    }
    if (player == null) {
      throw new IllegalArgumentException("The given player is null");
    }

    // Validate the move
    if (row < 0 || row >= grid.getRowCount() || col < 0 || col >= grid.getColCount()) {
      throw new IllegalArgumentException("Invalid row/column.");
    }
    if (grid.getCard(row, col) != null) {
      throw new IllegalStateException("Cell is already occupied.");
    }

    // Place the card on the grid
    GameCard chosenCard = player.removeCard(cardIdxInHand);
    try {
      grid.setCell(chosenCard, row, col);
    } catch (IllegalArgumentException | IllegalStateException e) {
      throw new IllegalStateException("Could not play card to grid: " + e.getMessage());
    }

    // Handle the battle phase
    handleBattle(chosenCard, row, col);

    // Check for game-over condition
    if (isGridFull()) {
      gameOver = true;
    }
  }

  @Override
  public boolean isGameOver() {
    return gameOver;
  }

  @Override
  public Player winningPlayer() {
    if (!gameOver) {
      throw new IllegalStateException("The game is still ongoing.");
    }

    int p1Score = countPlayerCardsOnGrid(player1);
    int p2Score = countPlayerCardsOnGrid(player2);

    if (p1Score > p2Score) {
      return player1;
    } else if (p2Score > p1Score) {
      return player2;
    } else {
      return null; // Game is a tie
    }
  }

  @Override
  public List<GameCard> getPlayerHand(Player player) {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started.");
    }
    return player.getHand();
  }

  @Override
  public GameCard[][] getGameGrid() {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started.");
    }

    int rows = grid.getRowCount();
    int cols = grid.getColCount();
    GameCard[][] gridState = new GameCard[rows][cols];
    for (int row = 0; row < rows; row++) {
      for (int col = 0; col < cols; col++) {
        gridState[row][col] = grid.getCard(row, col);
      }
    }
    return gridState;
  }

  private boolean isGridFull() {
    for (int row = 0; row < grid.getRowCount(); row++) {
      for (int col = 0; col < grid.getColCount(); col++) {
        if (grid.getCard(row, col) == null && grid.getCellType(row, col) == GameGrid.CellType.OCCUPIABLE) {
          return false;
        }
      }
    }
    return true;
  }

  private int countPlayerCardsOnGrid(Player player) {
    int count = 0;
    for (int row = 0; row < grid.getRowCount(); row++) {
      for (int col = 0; col < grid.getColCount(); col++) {
        GameCard card = grid.getCard(row, col);
        if (card != null && player.getHand().contains(card)) {
          count++;
        }
      }
    }
    return count;
  }

  // Handles the battle phase and combo step
  private void handleBattle(GameCard placedCard, int row, int col) {
    int[][] directions = {
            {-1, 0}, // North
            {1, 0},  // South
            {0, -1}, // West
            {0, 1}   // East
    };

    CardValue[] placedCardValues = {placedCard.north, placedCard.south, placedCard.west, placedCard.east};

    for (int i = 0; i < directions.length; i++) {
      int newRow = row + directions[i][0];
      int newCol = col + directions[i][1];

      if (newRow >= 0 && newRow < grid.getRowCount() && newCol >= 0 && newCol < grid.getColCount()) {
        GameCard adjacentCard = grid.getCard(newRow, newCol);

        // Check for opponent's card and perform battle
        /* uses currentPlayer meaning wont compile
        if (adjacentCard != null && !currentPlayer.getHand().contains(adjacentCard)) {
          CardValue adjacentCardValue = getOppositeDirectionValue(adjacentCard, i);

          if (placedCardValues[i].getValue() > adjacentCardValue.getValue()) {
            grid.setCell(placedCard, newRow, newCol);
            handleCombo(newRow, newCol);  // Trigger combo step
          }
        }
         */
      }
    }
  }

  // Recursive combo logic
  private void handleCombo(int row, int col) {
    GameCard comboCard = grid.getCard(row, col);
    handleBattle(comboCard, row, col);  // Recurse for combo step
  }

  private CardValue getOppositeDirectionValue(GameCard card, int directionIndex) {
    switch (directionIndex) {
      case 0: return card.south;  // North direction, compare with South
      case 1: return card.north;  // South direction, compare with North
      case 2: return card.east;   // West direction, compare with East
      case 3: return card.west;   // East direction, compare with West
      default: throw new IllegalArgumentException("Invalid direction index");
    }
  }
}
