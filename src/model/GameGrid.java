package model;

import java.io.FileReader;

/**
 * Represents the grid in a game of Three Trios.
 * The grid comprises a two-dimensional array of Cells. Holes are cells in which cards
 * cannot be placed, and are represented as nulls in the grid. All other cells may be
 * occupied by a card. If one of these cells contains a null card, it is empty, but can
 * be occupied. If one of these cells contains a card that is not null, it is occupied.
 */
final class GameGrid {
  Cell[][] grid;

  // Initializes the grid with the options specified by the given config FileReader
  GameGrid(FileReader config) {
    //TODO: construct grid with the given configuration
  }

  // Sets the card of the given cell to the given card
  void setCell(GameCard card, int row, int col) {
    grid[row][col].card = card;
  }

  // Returns a copy of the card occupying the given cell or null if there isn't one
  GameCard getCard(int row, int col) {
    GameCard card = grid[row][col].card;
    if (card != null) {
      // I don't like this because of the -1 cardId. Thought it was better than copying
      // over the id, might not even want to return a copy but rather the card itself
      // however this might allow for mutation?
      return new GameCard(-1, card.north, card.south, card.east, card.west);
    } else {
      return null;
    }
  }

  // Represents a cell in the game grid. If there is no card occupying the cell,
  // then card is null. If canBeOccupied is true then the cell may be occupied by a card,
  // otherwise it is a hole and cannot be occupied by a card
  private class Cell {
    public GameCard card;
    public boolean canBeOccupied;

  }

}
