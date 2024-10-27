package model;

import org.junit.Assert;
import org.junit.Test;

import java.io.File;
import java.util.List;

/**
 * Tests for implementation specific behaviors of ClassicThreeTriosModel.
 */
public class ClassicModelImplementationTests {

  @Test(expected = IllegalArgumentException.class)
  public void nullNameCardConstruction() {
    new GameCard(null, CardValue.ONE, CardValue.FOUR, CardValue.FIVE, CardValue.SIX);
  }

  @Test(expected = IllegalArgumentException.class)
  public void nullValueCardConstruction() {
    new GameCard("SkyWhale", CardValue.TEN, CardValue.EIGHT, null, CardValue.ONE);
  }

  @Test
  public void validCardConstruction() {
    String cardString;
    cardString = new GameCard("SkyWhale",
            CardValue.EIGHT, CardValue.TEN,
            CardValue.ONE, CardValue.THREE).toString();
    Assert.assertEquals("SkyWhale 8 A 1 3", cardString);
  }

  // Doesn't actually test anything, just printing to console for now
  @Test
  public void testGridConfig() {
    String path = "docs" + File.separator + "grid-three-by-three-holes-and-occupiable";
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
    String path = "docs" + File.separator + "card-database-seven-cards";
    List<GameCard> cards = ConfigReader.readCardDatabase(new File(path));
    System.out.println(listToString(cards));
  }

}

