package model;

import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class ClassicThreeTriosModel implements ThreeTriosModel {
  private GameGrid grid;
  private Player player1;
  private Player player2;
  private List<GameCard> player1Cards;
  private List<GameCard> player2Cards;
  private boolean gameStarted;
  private boolean gameOver;
  private Random rand;

  public ClassicThreeTriosModel() {
    this.gameStarted = false;
    this.gameOver = false;
    this.rand = null;
  }

  public ClassicThreeTriosModel(Random rand) {
    this.gameStarted = false;
    this.gameOver = false;
    this.rand = rand;
  }

  @Override
  public void startGame(File gridConfig, File cardDatabase) {
    if (gridConfig == null || cardDatabase == null) {
      throw new IllegalArgumentException("Config files cannot be null");
    }
    if (gameStarted || gameOver) {
      throw new IllegalStateException("The game has already started or the game is over");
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
    if (cardCells % 2 == 0) {
      throw new IllegalArgumentException("Number of cells in grid must be odd.");
    }
    int requiredCards = cardCells + 1;
    if (deck.size() < requiredCards) {
      throw new IllegalArgumentException("Not enough cards to fill the grid and players' hands.");
    }

    // Shuffle and deal cards to players
    if (rand == null) {
      Collections.shuffle(deck);
    } else {
      Collections.shuffle(deck, rand);
    }
    int handSize = requiredCards / 2;
    List<GameCard> p1Hand = new ArrayList<>(deck.subList(0, handSize));
    List<GameCard> p2Hand = new ArrayList<>(deck.subList(handSize, requiredCards));

    this.player1 = new HumanPlayer(Color.RED);
    player1.setHand(p1Hand);
    this.player2 = new HumanPlayer(Color.BLUE);
    player2.setHand(p2Hand);
    this.gameStarted = true;
    this.gameOver = false;
    player1Cards = new ArrayList<GameCard>();
    player2Cards = new ArrayList<GameCard>();
  }

  @Override
  public void playToGrid(Color color, int cardIdxInHand, int row, int col) {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started.");
    }
    if (gameOver) {
      throw new IllegalStateException("Game is over.");
    }
    if (color == null) {
      throw new IllegalArgumentException("The given color is null");
    }

    GameCard chosenCard;
    // Place the card on the grid
    if (color == Color.RED) {
      chosenCard = player1.removeCardFromHand(cardIdxInHand);
    } else if (color == Color.BLUE) {
      chosenCard = player2.removeCardFromHand(cardIdxInHand);
    } else {
      throw new IllegalArgumentException("Color must be red or blue");
    }
    try {
      grid.setCell(chosenCard, row, col);
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException("Invalid cardIdx, row, or col");
    } catch (IllegalStateException e) {
      throw new IllegalStateException("Cannot play a card to a hole");
    }

    // Handle the battle phase
    handleBattle(color, chosenCard, row, col);

    // Check for game-over condition
    if (grid.isGridFull()) {
      gameOver = true;
    }
  }

  @Override
  public boolean isGameOver() {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started.");
    }
    return gameOver;
  }

  @Override
  public Color winningPlayer() {
    if (!gameStarted) {
      throw new IllegalStateException("The game has not started.");
    }
    if (!gameOver) {
      throw new IllegalStateException("The game has not yet ended.");
    }

    int p1Score = countPlayerCardsOnGrid(player1);
    int p2Score = countPlayerCardsOnGrid(player2);

    if (p1Score > p2Score) {
      return Color.RED;
    } else if (p2Score > p1Score) {
      return Color.BLUE;
    } else {
      return null; // Game is a tie
    }
  }

  @Override
  public List<GameCard> getPlayerHand(Color color) {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started.");
    }
    if (color == Color.RED) {
      return player1.getHand();
    } else if (color == Color.BLUE) {
      return player2.getHand();
    } else {
      throw new IllegalArgumentException("Color must be red or blue");
    }
  }

  @Override
  public GameGrid getGameGrid() {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not started.");
    }
    return grid.copyGrid();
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
  private void handleBattle(Color currentPlayer, GameCard placedCard, int row, int col) {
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
        if (adjacentCard != null &&
                (player1.getHand().contains(adjacentCard) || player1Cards.contains(adjacentCard))) {
          CardValue adjacentCardValue = getOppositeDirectionValue(adjacentCard, i);

          if (placedCardValues[i].getValue() > adjacentCardValue.getValue()) {
            if (currentPlayer == Color.RED) {
              player1Cards.add(player2Cards.remove(player2Cards.indexOf(grid.getCard(newRow, newCol))));
            } else {
              player2Cards.add(player1Cards.remove(player1Cards.indexOf(grid.getCard(newRow, newCol))));
            }
            // grid.setCell(placedCard, newRow, newCol);  ??/
            handleCombo(currentPlayer, newRow, newCol);  // Trigger combo step
          }
        }
      }
    }
  }

  // Recursive combo logic
  private void handleCombo(Color currentPlayer, int row, int col) {
    GameCard comboCard = grid.getCard(row, col);
    handleBattle(currentPlayer, comboCard, row, col);  // Recurse for combo step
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

  @Override
  public List<GameCard> getRandomDeck(int size) {
    Random rand = new Random();
    List<GameCard> deck = new ArrayList<GameCard>();
    for (int length = 0; length < size; length++) {
      deck.add(new GameCard("length",
              CardValue.getByValue(rand.nextInt(10) + 1),
              CardValue.getByValue(rand.nextInt(10) + 1),
              CardValue.getByValue(rand.nextInt(10) + 1),
              CardValue.getByValue(rand.nextInt(10) + 1)));
    }
    return deck;
  }

  @Override
  public List<GameCard> getRandomDeck(int size, Random rand) {
    List<GameCard> deck = new ArrayList<GameCard>();
    for (int length = 0; length < size; length++) {
      deck.add(new GameCard("length",
              CardValue.getByValue(rand.nextInt(10) + 1),
              CardValue.getByValue(rand.nextInt(10) + 1),
              CardValue.getByValue(rand.nextInt(10) + 1),
              CardValue.getByValue(rand.nextInt(10) + 1)));
    }
    return deck;
  }

  @Override
  public int getNumRows() {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not yet started");
    }
    return grid.getRowCount();
  }

  @Override
  public int getNumCols() {
    if (!gameStarted) {
      throw new IllegalStateException("Game has not yet started");
    }
    return grid.getColCount();
  }

  @Override
  public GameCard getCardAt(int row, int col) {
    return grid.getCard(row, col);
  }

}
