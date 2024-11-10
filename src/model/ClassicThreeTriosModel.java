package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * A model representing the game of Three Trios. This model manages the game state,
 * player actions, the game grid, and the core logic for the placing and battle phases.
 *
 * <p>INVARIANT: Each card name within the game is unique.</p>
 */
public class ClassicThreeTriosModel implements ThreeTriosModel {
  private GameGrid grid;
  private List<GameCard> player1Hand;
  private List<GameCard> player2Hand;
  private List<GameCard> player1CardsOnGrid;
  private List<GameCard> player2CardsOnGrid;
  private PlayerColor currentPlayer;
  private boolean gameOver;

  /**
   * Constructor for ClassicThreeTriosModel that takes in a representation of the grid,
   * and a list of cards to initiate the game.
   * This is suitable for games where card dealing does not require predictable shuffling.
   * @param gridCells a 2-d array of cell types that will be used to construct the grid
   * @param cards the list of cards used to populate the players' hands:
   *              Each String in the list must follow the following format:<br>
   *              CARD_NAME NORTH SOUTH EAST WEST<br>
   *              With CARD_NAME being a unique String, and NORTH, SOUTH, EAST, and WEST,
   *              being any integer 1-9 inclusive, or the letter "A"
   * @throws IllegalArgumentException if the given grid or cards is null
   * @throws IllegalArgumentException if the given list of cards is not formatted properly
   * @throws IllegalArgumentException if the number of cards in the given list
   *    is less than the number of occupiable cells in the grid + 1
   */
  public ClassicThreeTriosModel(CellType[][] gridCells, List<String> cards) {
    this(gridCells, cards, null);
  }

  /**
   * Constructor for ClassicThreeTriosModel that takes in a representation of the grid,
   * a list of cards, and a random object to initiate the game.
   * This constructor allows control over random events in the game, useful for testing.
   * @param gridCells a 2-d array of cell types that will be used to construct the grid
   * @param cards the list of cards used to populate the players' hands:
   *    *         Each String in the list must follow the following format:<br>
   *    *         CARD_NAME NORTH SOUTH EAST WEST<br>
   *    *         With CARD_NAME being a unique String, and NORTH, SOUTH, EAST, and WEST,
   *    *         being any integer 1-9 inclusive, or the letter "A"
   * @param rand the Random instance to be used for random events in the game
   * @throws IllegalArgumentException if the given grid or cards is null
   * @throws IllegalArgumentException if the given list of cards is not formatted properly
   * @throws IllegalArgumentException if the number of cards in the given list
   *    is less than the number of occupiable cells in the grid + 1
   */
  public ClassicThreeTriosModel(CellType[][] gridCells, List<String> cards, Random rand) {

    // Read the grid configuration and card database
    grid = new GameGrid(gridCells);

    // Ensure enough cards to fill the grid and players' hands
    int cardCells = grid.countOccupiableCells();
    int requiredCards = cardCells + 1;
    if (cards.size() < requiredCards) {
      throw new IllegalArgumentException("Not enough cards to fill the grid and players' hands.");
    }

    // Shuffle and populate player hands
    List<GameCard> deck;
    try {
      deck = buildDeck(cards);
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException("Card Strings are not properly formatted");
    }
    if (rand == null) {
      Collections.shuffle(deck);
    } else {
      Collections.shuffle(deck, rand);
    }
    int handSize = requiredCards / 2;
    List<GameCard> p1Hand = new ArrayList<>(deck.subList(0, handSize));
    List<GameCard> p2Hand = new ArrayList<>(deck.subList(handSize, requiredCards));

    player1Hand = p1Hand;
    player2Hand = p2Hand;
    player1CardsOnGrid = new ArrayList<GameCard>();
    player2CardsOnGrid = new ArrayList<GameCard>();
    currentPlayer = PlayerColor.RED;
    this.gameOver = false;
  }

  // Constructs a deck of cards by parsing Strings in the given list of Strings
  private List<GameCard> buildDeck(List<String> cards) throws IllegalArgumentException {
    List<GameCard> deck = new ArrayList<GameCard>();
    for (String card : cards) {
      String[] cardFields = card.split(" ");
      if (cardFields.length < 5) {
        throw new IllegalArgumentException("Card Strings are not properly formatted");
      }
      String cardName = cardFields[0];
      CardValue north;
      CardValue south;
      CardValue east;
      CardValue west;
      try {
        north = CardValue.getByAbbrev(cardFields[1]);
        south = CardValue.getByAbbrev(cardFields[2]);
        east = CardValue.getByAbbrev(cardFields[3]);
        west = CardValue.getByAbbrev(cardFields[4]);
      } catch (IllegalArgumentException e) {
        throw new IllegalArgumentException("Card Strings are not properly formatted");
      }
      deck.add(new GameCard(cardName, north, south, east, west));
    }
    return deck;
  }

  @Override
  public void playToGrid(int cardIdxInHand, int row, int col) {
    if (gameOver) {
      throw new IllegalStateException("Game is over");
    }

    // Remove card from player hand and add it to the grid.
    // Ensures that the player object recognizes this
    GameCard chosenCard;
    try {
      chosenCard = removeCardFromCurrentPlayerHand(cardIdxInHand);
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException("The given cardIdxInHand must map to a card in the " +
              "current player's hand");
    }
    addToCurrentPlayerCardsOnGrid(chosenCard);

    // Place the card on the grid
    try {
      grid.setCell(chosenCard, row, col);
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException("Invalid cardIdx, row, or col");
    } catch (IllegalStateException e) {
      throw new IllegalStateException("Cannot play a card to a hole");
    }

    // Handle the battle phase
    handleBattle(grid, chosenCard, row, col);

    // Check for game-over condition and update if necessary
    if (grid.isGridFull()) {
      gameOver = true;
    }

    // Switch player turn
    if (currentPlayer == PlayerColor.RED) {
      currentPlayer = PlayerColor.BLUE;
    } else {
      currentPlayer = PlayerColor.RED;
    }
  }

  private GameCard removeCardFromCurrentPlayerHand(int cardIdxInHand) {
    if (currentPlayer == PlayerColor.RED) {
      try {
        return player1Hand.remove(cardIdxInHand);
      } catch (IndexOutOfBoundsException e) {
        throw new IllegalArgumentException();
      }
    } else {
      try {
        return player2Hand.remove(cardIdxInHand);
      } catch (IndexOutOfBoundsException e) {
        throw new IllegalArgumentException();
      }
    }
  }

  private void addToCurrentPlayerCardsOnGrid(GameCard card) {
    if (currentPlayer == PlayerColor.RED) {
      player1CardsOnGrid.add(card);
    } else {
      player2CardsOnGrid.add(card);
    }
  }

  @Override
  public boolean isGameOver() {
    return gameOver;
  }

  @Override
  public PlayerColor winningPlayer() {
    if (!gameOver) {
      throw new IllegalStateException("Game has not ended");
    }

    int p1Score = player1Hand.size() + player1CardsOnGrid.size();
    int p2Score = player2Hand.size() + player2CardsOnGrid.size();

    if (p1Score > p2Score) {
      return PlayerColor.RED;
    } else if (p2Score > p1Score) {
      return PlayerColor.BLUE;
    } else {
      return null; // Game is a tie
    }
  }

  @Override
  public List<GameCard> getPlayerHand(PlayerColor color) {
    if (color == null) {
      throw new IllegalArgumentException("Color cannot be null");
    }
    List<GameCard> copy = new ArrayList<GameCard>();
    List<GameCard> requestedPlayerHand;
    if (color == PlayerColor.RED) {
      requestedPlayerHand = player1Hand;
    } else {
      requestedPlayerHand = player2Hand;
    }
    copy.addAll(requestedPlayerHand);
    return copy;
  }

  // Handles the battle phase and combo step
  private void handleBattle(GameGrid grid, GameCard placedCard, int row, int col) {
    int[][] directions = {
            {-1, 0}, // North
            {1, 0},  // South
            {0, 1},  // West
            {0, -1}  // East
    };

    CardValue[] placedCardValues = {placedCard.north, placedCard.south,
                                    placedCard.west, placedCard.east};

    for (int i = 0; i < directions.length; i++) {
      int newRow = row + directions[i][0];
      int newCol = col + directions[i][1];

      if (newRow >= 0 && newRow < grid.getRowCount()
              && newCol >= 0 && newCol < grid.getColCount()) {
        GameCard adjacentCard = grid.getCard(newRow, newCol);

        // Check for opponent's card and perform battle
        if (adjacentCard != null
                && (!getCurrentPlayerHand().contains(adjacentCard)
                        && !getCurrentPlayerCardsOnGrid().contains(adjacentCard))) {
          CardValue adjacentCardValue = getOppositeDirectionValue(adjacentCard, i);
          if (placedCardValues[i].getValue() > adjacentCardValue.getValue()) {
            if (currentPlayer == PlayerColor.RED) {
              player1CardsOnGrid.add(player2CardsOnGrid.remove(player2CardsOnGrid.indexOf(
                      grid.getCard(newRow, newCol))));
            } else {
              player2CardsOnGrid.add(player1CardsOnGrid.remove(player1CardsOnGrid.indexOf(
                      grid.getCard(newRow, newCol))));
            }
            handleCombo(grid, newRow, newCol);  // Trigger combo step
          }
        }
      }
    }
  }

  private List<GameCard> getCurrentPlayerHand() {
    if (currentPlayer == PlayerColor.RED) {
      return player1Hand;
    } else {
      return player2Hand;
    }
  }

  private List<GameCard> getCurrentPlayerCardsOnGrid() {
    if (currentPlayer == PlayerColor.RED) {
      return player1CardsOnGrid;
    } else {
      return player2CardsOnGrid;
    }
  }

  // Recursive combo logic
  private void handleCombo(GameGrid grid, int row, int col) {
    GameCard comboCard = grid.getCard(row, col);
    handleBattle(grid, comboCard, row, col);  // Recurse for combo step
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
  public int getNumGridRows() {
    return grid.getRowCount();
  }

  @Override
  public int getNumGridCols() {
    return grid.getColCount();
  }

  @Override
  public GameCard getCardAt(int row, int col) {
    try {
      return grid.getCard(row, col);
    } catch (IndexOutOfBoundsException e) {
      throw new IllegalArgumentException("Invalid row or column");
    }
  }

  @Override
  public PlayerColor getCurrentPlayer() {
    return currentPlayer;
  }

  @Override
  public PlayerColor cardOwner(GameCard card) {
    if (card == null) {
      throw new IllegalArgumentException("Given card is null");
    }
    if (player1Hand.contains(card) || player1CardsOnGrid.contains(card)) {
      return PlayerColor.RED;
    } else if (player2Hand.contains(card) || player2CardsOnGrid.contains(card)) {
      return PlayerColor.BLUE;
    } else {
      throw new IllegalArgumentException("Given card is not in the game");
    }
  }

  @Override
  public boolean isHole(int row, int col) {
    boolean isHole;
    try {
      isHole = grid.isCellHole(row, col);
    } catch (IndexOutOfBoundsException e) {
      throw new IllegalArgumentException("The given row, col do not correspond to a grid cell");
    }
    return isHole;
  }

  @Override
  public int howManyFlips(int cardIdxInHand, int row, int col) {
    // TODO: Implement this
    // TODO: Create private playToGrid and handleBattle helpers that do the bulk of the
    //        heavy-lifting and take in grids as a param however the public functions will
    //        call the helpers with the models grid as an arg whereas when used for this function
    //        with a copy of the grid, the helper can be called directly so as to not muatate the
    //        current game grid.
    // copy grid
    // play card to a cell in the copy
    // handle the battle using the copy
    // calculate the number of player cards on grid after play compared to before
    // return that number
    return 0; // stub
  }

}
