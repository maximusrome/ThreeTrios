package model;

import java.io.FileReader;

/**
 * Represents the grid in a game of Three Trios.
 * The grid comprises a two-dimensional array of Cells. Holes are cells in which cards
 * cannot be placed, and are represented as nulls in the grid. All other cells may be
 * occupied by a card. If one of these cells contains a null card, it is empty, but can
 * be occupied. If one of these cells contains a card that is not null, it is occupied.
 */
class GameGrid {
  //TODO: document everything!
  Cell[][] grid;

  GameGrid(FileReader config) {
    //TODO: construct grid with the given configuration
  }

  // Sets the card of the given cell to the given card
  void setCell(GameCard card, int row, int col) {
    //TODO: should set the card of the given cell to the given card
  }

  // Gets the card occupyin
  void getCard() {

  }

  // Represents a cell in the game grid
  private class Cell {
    // Returns true if the cell is empty, false if not
    boolean isEmpty();
    // Returns true if the cell is occupiable, false if not
    boolean canBeOccupied();
    // Returns the card that occupies the cell, or null if there isn't one
    GameCard getCard();
    // Sets the card occupying the cell to the given one
    void setCard(GameCard card);

  }

}
