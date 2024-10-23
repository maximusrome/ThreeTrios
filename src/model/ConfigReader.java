package model;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.Scanner;

/**
 * Behaviors for reading grid config and card database files.
 */
class ConfigReader {

  static GameGrid readGridConfig(File gridConfig) {
    try (Scanner scanner = new Scanner(gridConfig)) {
      int rows = tryNextInt(scanner);
      int cols = tryNextInt(scanner);
      GameGrid.CellType[][] types = new GameGrid.CellType[rows][cols];

      for (int row = 0; row < rows; row++) {
        char[] rowOfCells = tryNextLine(scanner).toCharArray();
        for (int col = 0; col < cols; col++) {
          if (rowOfCells[col] == 'C') {
            types[row][col] = GameGrid.CellType.OCCUPIABLE;
          } else if (rowOfCells[col] == 'X') {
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
