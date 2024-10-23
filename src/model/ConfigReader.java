package model;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.Scanner;

/**
 * Behaviors for reading grid config and card database files.
 */
class ConfigReader {

  // Scans through the given file and produces a GameGrid according to the options specified
  // Throws an IllegalArgumentException if the file is not formatted properly or if the file
  // could not be found. The file should follow this format:
  // ROWS COLS
  // ROW_0
  // ROW_1
  // ROW_2
  // ...
  static GameGrid readGridConfig(File gridConfig) {
    try (Scanner scanner = new Scanner(gridConfig)) {
      // Get number of rows and columns from the file
      int rows = tryNextInt(scanner);
      int cols = tryNextInt(scanner);
      if (scanner.hasNextInt()) {
        throw new IllegalArgumentException("Config file not formatted properly");
      }
      // Initialize 2D array of types with the scanned number of rows and columns
      GameGrid.CellType[][] types = new GameGrid.CellType[rows][cols];
      tryNextLine(scanner);

      // Populate the array of types by scanning each line in the config file
      for (int row = 0; row < rows; row++) {
          char[] rowOfCells = tryNextLine(scanner).toCharArray();
        for (int col = 0; col < cols; col++) {
          char currentCell;
          try {
            currentCell = rowOfCells[col];
          } catch (IndexOutOfBoundsException e) {
            throw new IllegalArgumentException("Config file is not formatted properly");
          }
          if (currentCell == 'C') {
            types[row][col] = GameGrid.CellType.OCCUPIABLE;
          } else if (currentCell == 'X') {
            types[row][col] = GameGrid.CellType.HOLE;
          } else {
            throw new IllegalArgumentException("Config file is not formatted properly");
          }
        }
      }

      return new GameGrid(types);
    } catch (FileNotFoundException e) {
      throw new IllegalArgumentException("File could not be found");
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("Config file is not formatted properly");
    }
  }

  // Advances this scanner past the current line if there is another,
  // and throws an IllegalArgumentException if not
  private static String tryNextLine(Scanner scanner) {
    if (scanner.hasNextLine()) {
      return scanner.nextLine();
    } else {
      throw new IllegalArgumentException("Config file is not formatted properly");
    }
  }

  // Returns the next integer if there is one, and throw an IllegalArgumentException if not
  private static int tryNextInt(Scanner scanner) {
    if (scanner.hasNextInt()) {
      return scanner.nextInt();
    } else {
      throw new IllegalArgumentException("Config file is not formatted properly");
    }
  }

  static List<GameCard> readCardDatabase(File cardDatabase) {
    return null; //TODO: implement this
  }

}
