package model;

import org.junit.Assert;
import org.junit.Test;

import java.io.File;
import java.util.List;

import controller.ConfigReader;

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
    GameGrid grid = new GameGrid(ConfigReader.readGridConfig(gridConfig3By3));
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
    List<String> cards = ConfigReader.readCardDatabase(cardDatabase7Cards);
    Assert.assertEquals("CorruptKing", cards.get(0).split(" ")[0]);
    Assert.assertEquals("AngryDragon", cards.get(1).split(" ")[0]);
    Assert.assertEquals("WindBird", cards.get(2).split(" ")[0]);
    Assert.assertEquals("HeroKnight", cards.get(3).split(" ")[0]);
    Assert.assertEquals("WorldDragon", cards.get(4).split(" ")[0]);
    Assert.assertEquals("SkyWhale", cards.get(5).split(" ")[0]);
    Assert.assertEquals("PaperPenguin", cards.get(6).split(" ")[0]);
  }

  @Test(expected = IllegalArgumentException.class)
  public void readCardDatabaseInvalidFormat() {
    File badFormat = new File("docs" + File.separator +
            "bad-format");
    ConfigReader.readCardDatabase(badFormat);
  }

  @Test(expected = IllegalArgumentException.class)
  public void readCardDatabaseNonUniqueNames() {
    File nonUniqueNames = new File("docs" + File.separator +
            "card-db-non-unique-names");
    ConfigReader.readCardDatabase(nonUniqueNames);
  }

  // GameGrid Tests

  @Test
  public void testGameGridRowAndColumnCount() {
    File gridConfig3By3 = new File("docs" + File.separator +
            "grid-three-by-three-holes-and-occupiable");
    GameGrid grid = new GameGrid(ConfigReader.readGridConfig(gridConfig3By3));
    Assert.assertEquals(3, grid.getRowCount());
    Assert.assertEquals(3, grid.getColCount());
  }

  @Test
  public void testIsCellHole() {
    File gridConfig3By3 = new File("docs" + File.separator +
            "grid-three-by-three-holes-and-occupiable");
    GameGrid grid = new GameGrid(ConfigReader.readGridConfig(gridConfig3By3));
    Assert.assertTrue(grid.isCellHole(0, 0));
    Assert.assertFalse(grid.isCellHole(0, 1));
  }

  @Test
  public void testCountOccupiableCells() {
    File gridConfig3By3 = new File("docs" + File.separator +
            "grid-three-by-three-holes-and-occupiable");
    GameGrid grid = new GameGrid(ConfigReader.readGridConfig(gridConfig3By3));
    Assert.assertEquals(3, grid.countOccupiableCells());
  }

  @Test
  public void testSetCellAddsCard() {
    File gridConfig3By3 = new File("docs" + File.separator +
            "grid-three-by-three-holes-and-occupiable");
    GameGrid grid = new GameGrid(ConfigReader.readGridConfig(gridConfig3By3));
    GameCard card = new GameCard("Dragon", CardValue.FOUR,
            CardValue.THREE, CardValue.TWO, CardValue.ONE);
    grid.setCell(card, 0, 1);
    Assert.assertEquals(card, grid.getCard(0, 1));
  }

  @Test(expected = IllegalStateException.class)
  public void testSetCellInHoleThrowsException() {
    File gridConfig3By3 = new File("docs" + File.separator +
            "grid-three-by-three-holes-and-occupiable");
    GameGrid grid = new GameGrid(ConfigReader.readGridConfig(gridConfig3By3));
    GameCard card = new GameCard("Dragon", CardValue.FOUR,
            CardValue.THREE, CardValue.TWO, CardValue.ONE);
    grid.setCell(card, 0, 0);
  }

  @Test
  public void testCopyGridCreatesSeparateInstance() {
    File gridConfig3By3 = new File("docs" + File.separator +
            "grid-three-by-three-holes-and-occupiable");
    GameGrid grid = new GameGrid(ConfigReader.readGridConfig(gridConfig3By3));
    GameGrid copiedGrid = grid.copyGrid();
    Assert.assertNotSame(grid, copiedGrid);
    Assert.assertEquals(grid.getRowCount(), copiedGrid.getRowCount());
    Assert.assertEquals(grid.getColCount(), copiedGrid.getColCount());
    Assert.assertTrue(copiedGrid.isCellHole(0, 0));
  }

  // HumanPlayer Tests

  @Test
  public void testSetHandAddsCards() {
    HumanPlayer player = new HumanPlayer();
    List<GameCard> cards = List.of(new GameCard("Dragon",
            CardValue.FOUR, CardValue.THREE, CardValue.TWO, CardValue.ONE));
    player.setHand(cards);
    Assert.assertEquals(1, player.getHand().size());
  }

  @Test(expected = IllegalArgumentException.class)
  public void testSetHandThrowsOnNull() {
    HumanPlayer player = new HumanPlayer();
    player.setHand(null);
  }

  @Test
  public void testRemoveCardFromHand() {
    HumanPlayer player = new HumanPlayer();
    List<GameCard> cards = List.of(new GameCard("Dragon",
            CardValue.FOUR, CardValue.THREE, CardValue.TWO, CardValue.ONE));
    player.setHand(cards);
    GameCard removedCard = player.removeCardFromHand(0);
    Assert.assertEquals("Dragon", removedCard.cardName);
    Assert.assertTrue(player.getHand().isEmpty());
  }

  @Test(expected = IllegalArgumentException.class)
  public void testRemoveCardFromHandThrowsOnInvalidIndex() {
    HumanPlayer player = new HumanPlayer();
    player.removeCardFromHand(1);  // Invalid index
  }

  @Test
  public void testGetCardsOnGridInitiallyEmpty() {
    HumanPlayer player = new HumanPlayer();
    Assert.assertTrue(player.getCardsOnGrid().isEmpty());
  }

  @Test
  public void testGetHandReturnsCopy() {
    HumanPlayer player = new HumanPlayer();
    List<GameCard> cards = List.of(new GameCard("Dragon",
            CardValue.FOUR, CardValue.THREE, CardValue.TWO, CardValue.ONE));
    player.setHand(cards);
    List<GameCard> handCopy = player.getHand();
    handCopy.clear(); // Attempt to modify the copy
    Assert.assertEquals(1, player.getHand().size()); // Ensure original hand
  }
}