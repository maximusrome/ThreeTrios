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

  @Test
  public void readGridConfig() {
    File gridConfig3By3 = new File("docs" + File.separator +
            "grid-three-by-three-holes-and-occupiable");
    GameGrid grid = ConfigReader.readGridConfig(gridConfig3By3);
    Assert.assertFalse(grid.isGridFull());
    Assert.assertEquals(3, grid.getRowCount());
    Assert.assertEquals(3, grid.getColCount());
    Assert.assertTrue(grid.isCellHole(0, 0));
    Assert.assertTrue(grid.isCellHole(1, 0));
    Assert.assertTrue(grid.isCellHole(2, 0));
    Assert.assertTrue(grid.isCellHole(0, 2));
    Assert.assertTrue(grid.isCellHole(1, 2));
    Assert.assertTrue(grid.isCellHole(2, 2));
    Assert.assertFalse(grid.isCellHole(0, 1));
    Assert.assertFalse(grid.isCellHole(1, 1));
    Assert.assertFalse(grid.isCellHole(2, 1));
  }

  @Test(expected = IllegalArgumentException.class)
  public void readGridConfigInvalidFormat() {
    File badFormat = new File("docs" + File.separator +
            "bad-format");
    ConfigReader.readGridConfig(badFormat);
  }

  @Test
  public void readCardDatabase() {
    File cardDatabase7Cards = new File("docs" + File.separator +
            "card-database-seven-cards");
    List<GameCard> cards = ConfigReader.readCardDatabase(cardDatabase7Cards);
    Assert.assertEquals("CorruptKing", cards.get(0).cardName);
    Assert.assertEquals("AngryDragon", cards.get(1).cardName);
    Assert.assertEquals("WindBird", cards.get(2).cardName);
    Assert.assertEquals("HeroKnight", cards.get(3).cardName);
    Assert.assertEquals("WorldDragon", cards.get(4).cardName);
    Assert.assertEquals("SkyWhale", cards.get(5).cardName);
    Assert.assertEquals("PaperPenguin", cards.get(6).cardName);
  }

  @Test(expected = IllegalArgumentException.class)
  public void readCardDatabaseInvalidFormat() {
    File badFormat = new File("docs" + File.separator +
            "bad-format");
    ConfigReader.readCardDatabase(badFormat);
  }

  //TODO: Test all GameGrid behaviors

  //TODO: Test all HumanPlayer behaviors

}

