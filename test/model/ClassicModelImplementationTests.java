package model;

import org.junit.Test;

import java.io.File;
import java.util.List;

/**
 * Tests for implementation specific behaviors of ClassicThreeTriosModel.
 */
public class ClassicModelImplementationTests {

  // Doesn't actually test anything, just printing to console for now
  @Test
  public void testGridConfig() {
    String path = "docs" + File.separator + "gridconfig";
    GameGrid grid = ConfigReader.readGridConfig(new File(path));
    System.out.println(grid);
  }

  // Currently using to check that the card database can be read properly
  // Used in testCardDatabase
  public String listToString(List<GameCard> cards) {
    String str = "";
    for (GameCard card : cards) {
      str += card.toString() + "\n";
    }
    return str;
  }

  // Doesn't actually test anything, just printing to console for now
  @Test
  public void testCardDatabase() {
    String path = "docs" + File.separator + "carddatabase";
    List<GameCard> cards = ConfigReader.readCardDatabase(new File(path));
    System.out.println(listToString(cards));
  }

}

