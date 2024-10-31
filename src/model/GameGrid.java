package model;

/**
 * Represents the grid in a game of Three Trios.
 * The grid comprises a two-dimensional array of Cells. Holes are cells in which cards
 * cannot be placed, and are represented as nulls in the grid. All other cells may be
 * occupied by a card. If one of these cells contains a null card, it is empty, but can
 * be occupied. If one of these cells contains a card that is not null, it is occupied.
 */
final class GameGrid {
  private final Cell[][] grid;

  // Initializes the grid with the specified number of rows and columns, where each cell
  // is either a hole or occupiable according to the given 2D-array of types.
  // Throws an IllegalArgumentException if the number of rows or columns is less than three
  // or if rows is not equal to the number of rows in the types array or if
  GameGrid(CellType[][] types) {
    int rows = types.length;
    int cols = types[0].length;
    if (rows < 1 || cols < 1) {
      throw new IllegalArgumentException("Grid size too small");
    }
    grid = new Cell[types.length][types[0].length];
    for (int row = 0; row < rows; row++) {
      for (int col = 0; col < cols; col++) {
        grid[row][col] = new Cell(null, types[row][col]);
      }
    }
  }

  public boolean isCellHole(int row, int col) {
    return (grid[row][col].cellType == CellType.HOLE);
  }

  // Returns the number of rows in the grid
  public int getRowCount() {
    return grid.length;
  }

  // Returns the number of columns in the grid
  public int getColCount() {
    return grid[0].length;
  }

  public boolean isGridFull() {
    for (int row = 0; row < getRowCount(); row++) {
      for (int col = 0; col < getColCount(); col++) {
        if (getCard(row, col) == null && grid[row][col].cellType == GameGrid.CellType.OCCUPIABLE) {
          return false;
        }
      }
    }
    return true;
  }

  // Sets the card of the given cell to the given card, and
  // throws an IllegalStateException if the given cell is a hole
  // throws an IllegalArgumentException if the given row and col do not correspond
  // to a cell in the grid
  public void setCell(GameCard card, int row, int col) {
    Cell cell;
    try {
      cell = grid[row][col];
    } catch (IndexOutOfBoundsException e) {
      throw new IllegalArgumentException(
              "Given row and col do not correspond to a cell in the grid");
    }
    if (cell.cellType == CellType.HOLE) {
      throw new IllegalStateException("Cannot set the card of a hole");
    } else if (cell.cellType == CellType.OCCUPIABLE && cell.card != null) {
      throw new IllegalStateException("Cannot set the card of a cell that is already occupied");
    } else {
      grid[row][col].card = card;
    }
  }

  // Returns a copy of this grid
  public GameGrid copyGrid() {
    int rows = grid.length;
    int cols = grid[0].length;
    CellType[][] types = new CellType[rows][cols];
    for (int row = 0; row < rows; row++) {
      for (int col = 0; col < cols; col++) {
        types[row][col] = grid[row][col].cellType;
      }
    }
    GameGrid copy = new GameGrid(types);
    for (int row = 0; row < rows; row++) {
      for (int col = 0; col < cols; col++) {
        if (grid[row][col].cellType == CellType.OCCUPIABLE) {
          copy.setCell(getCard(row, col), row, col);
        }
      }
    }
    return copy;
  }

  // Returns the card occupying the given cell or null if there isn't one
  public GameCard getCard(int row, int col) {
    return grid[row][col].card;
  }

  // Represents whether a cell is occupiable or not
  public enum CellType {
    HOLE,
    OCCUPIABLE;

  }

  /**
   * Counts the number of OCCUPIABLE cells in the grid.
   * This is needed to determine how many cards can be placed on the grid.
   * @return the number of OCCUPIABLE cells
   */
  public int countOccupiableCells() {
    int count = 0;
    for (int row = 0; row < grid.length; row++) {
      for (int col = 0; col < grid[0].length; col++) {
        if (grid[row][col].cellType == CellType.OCCUPIABLE) {
          count++;
        }
      }
    }
    return count;
  }

  // Represents a cell in the game grid. If there is no card occupying the cell,
  // then card is null. If canBeOccupied is true then the cell may be occupied by a card,
  // otherwise it is a hole and cannot be occupied by a card
  private static class Cell {
    public GameCard card;
    public CellType cellType;

    Cell(GameCard card, CellType type) {
      this.card = card;
      this.cellType = type;
    }

    public String toString() {
      String str = "";
      if (cellType == CellType.HOLE) {
        str += "X";
      } else if (cellType == CellType.OCCUPIABLE) {
        str += "C";
      }
      return str;
    }

  }

  public String toString() {
    String str = "";
    int rows = grid.length;
    int cols = grid[0].length;
    for (int row = 0; row < rows; row++) {
      str += "\n";
      for (int col = 0; col < cols; col++) {
        str += grid[row][col].toString();
        if (grid[row][col].card != null) {
          str += grid[row][col].card.toString();
        } else {
          str += "no-card";
        }
      }
    }
    return str;
  }


}
