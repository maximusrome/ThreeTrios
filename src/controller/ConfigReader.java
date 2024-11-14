package controller;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

import model.CellType;

/**
 * Behaviors for reading grid config and card database files.
 */
public class ConfigReader {

  /**
   * Scans through the given file and produces a 2d array of cell-types
   * according to the options specified.
   * Throws an IllegalArgumentException if the file is not formatted properly or if the file
   * could not be found. The file should follow this format:<br>
   * ROWS COLS<br>
   * ROW_0<br>
   * ROW_1<br>
   * ROW_2<br>
   * ...<br>
   * With both ROWS and COLS being integers >= 1, and each row being a string of consecutive 'X's
   * and 'C's, with 'X's representing holes in the grid, and 'C's representing occupiable cells.
   *
   * @param gridConfig the file containing the grid config details
   * @return the 2d array of cell-types representing the grid
   */

  public static CellType[][] readGridConfig(File gridConfig) {
    try (Scanner scanner = new Scanner(gridConfig)) {
      // Get number of rows and columns from the file
      int rows = tryNextInt(scanner);
      int cols = tryNextInt(scanner);
      if (scanner.hasNextInt()) {
        throw new IllegalArgumentException("Config file not formatted properly");
      }
      // Initialize 2D array of types with the scanned number of rows and columns
      CellType[][] types = new CellType[rows][cols];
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
            types[row][col] = CellType.OCCUPIABLE;
          } else if (currentCell == 'X') {
            types[row][col] = CellType.HOLE;
          } else {
            throw new IllegalArgumentException("Config file is not formatted properly");
          }
        }
      }

      return types;
    } catch (FileNotFoundException e) {
      throw new IllegalArgumentException("File could not be found");
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("Config file is not formatted properly");
    }
  }

  /**
   * Scans through the given file and produces a list of String representations of cards
   * according to the options specified. Throws an IllegalArgumentException if the file is not
   * formatted properly or if the file could not be found. The file should follow this format:<br>
   * CARD_NAME NORTH SOUTH EAST WEST<br>
   * CARD_NAME NORTH SOUTH EAST WEST<br>
   * CARD_NAME NORTH SOUTH EAST WEST<br>
   * ...<br>
   * With CARD_NAME being a unique String, and NORTH, SOUTH, EAST, and WEST, being any integer
   * 1-9 inclusive, or the letter "A".
   * @param cardDatabase the file to be read
   * @return a list of Strings, each one representing a card in the database
   */
  public static List<String> readCardDatabase(File cardDatabase) {
    List<String> cards = new ArrayList<String>();
    try (Scanner scanner = new Scanner(cardDatabase)) {
      cards.add(makeCardString(scanner, cards));
      while (scanner.hasNextLine()) {
        scanner.nextLine();
        cards.add(makeCardString(scanner, cards));
      }
      return cards;
    } catch (FileNotFoundException e) {
      throw new IllegalArgumentException("File could not be found");
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("Config file is not formatted properly");
    }
  }

  // Determines whether the given card name is unique
  private static boolean nameUnique(String name, List<String> currentDeck) {
    for (String card : currentDeck) {
      String[] cardFields = card.split(" ");
      if (name == cardFields[0]) {
        return false;
      }
    }
    return true;
  }

  // Constructs a String that represents a GameCard with the values scanned by
  // the given Scanner
  private static String makeCardString(Scanner scanner, List<String> currentDeck) {
    String card = "";
    String cardName = tryNext(scanner);
    if (!nameUnique(cardName, currentDeck)) {
      throw new IllegalArgumentException("All card names must be unique");
    }
    String north = tryNext(scanner) + " ";
    String south = tryNext(scanner) + " ";
    String east = tryNext(scanner) + " ";
    String west = tryNext(scanner);
    return card + cardName + " " + north + south + east + west;
  }

  // Returns the next String if there is one, and throws an IllegalArgumentException if not
  private static String tryNext(Scanner scanner) {
    String next;
    try {
      next = scanner.next();
    } catch (NoSuchElementException e) {
      throw new IllegalArgumentException("Config file is not formatted properly");
    }
    return next;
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

}
