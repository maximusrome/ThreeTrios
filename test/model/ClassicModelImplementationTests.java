package model;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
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

  //TODO: Test readGridConfig

  //TODO: Test readCardDatabase

  //TODO: Test all GameGrid behaviors

  private GameGrid gridWithHoles;
  private GameGrid gridWithoutHoles;

  @Before
  public void setUp() {
    // Initialize grids with and without holes
    GameGrid.CellType[][] typesWithHoles = {
            {GameGrid.CellType.OCCUPIABLE, GameGrid.CellType.HOLE, GameGrid.CellType.OCCUPIABLE},
            {GameGrid.CellType.OCCUPIABLE, GameGrid.CellType.OCCUPIABLE, GameGrid.CellType.HOLE},
            {GameGrid.CellType.HOLE, GameGrid.CellType.OCCUPIABLE, GameGrid.CellType.OCCUPIABLE}
    };
    GameGrid.CellType[][] typesWithoutHoles = {
            {GameGrid.CellType.OCCUPIABLE, GameGrid.CellType.OCCUPIABLE, GameGrid.CellType.OCCUPIABLE},
            {GameGrid.CellType.OCCUPIABLE, GameGrid.CellType.OCCUPIABLE, GameGrid.CellType.OCCUPIABLE},
            {GameGrid.CellType.OCCUPIABLE, GameGrid.CellType.OCCUPIABLE, GameGrid.CellType.OCCUPIABLE}
    };

    gridWithHoles = new GameGrid(typesWithHoles);
    gridWithoutHoles = new GameGrid(typesWithoutHoles);
  }

  @Test
  public void testRowAndColumnCount() {
    Assert.assertEquals(3, gridWithHoles.getRowCount());
    Assert.assertEquals(3, gridWithHoles.getColCount());
  }

  @Test(expected = IllegalArgumentException.class)
  public void testInvalidGridDimensions() {
    GameGrid.CellType[][] invalidGrid = {{}, {}};
    new GameGrid(invalidGrid);
  }

  @Test
  public void testIsCellHole() {
    Assert.assertTrue(gridWithHoles.isCellHole(0, 1));  // Hole cell
    Assert.assertFalse(gridWithHoles.isCellHole(0, 0)); // Occupiable cell
  }

  @Test
  public void testCountOccupiableCells() {
    Assert.assertEquals(6, gridWithHoles.countOccupiableCells());
    Assert.assertEquals(9, gridWithoutHoles.countOccupiableCells());
  }

  @Test
  public void testSetCellAddsCard() {
    GameCard testCard = new GameCard("Dragon", CardValue.FOUR, CardValue.THREE, CardValue.TWO, CardValue.ONE);
    gridWithoutHoles.setCell(testCard, 0, 0);
    Assert.assertEquals(testCard, gridWithoutHoles.getCard(0, 0));
  }

  @Test(expected = IllegalStateException.class)
  public void testSetCellInHoleThrowsException() {
    GameCard testCard = new GameCard("Dragon", CardValue.FOUR, CardValue.THREE, CardValue.TWO, CardValue.ONE);
    gridWithHoles.setCell(testCard, 0, 1);  // Attempt to place a card in a hole
  }

  @Test(expected = IllegalStateException.class)
  public void testSetCellInOccupiedCellThrowsException() {
    GameCard firstCard = new GameCard("Phoenix", CardValue.EIGHT, CardValue.TWO, CardValue.SIX, CardValue.FIVE);
    GameCard secondCard = new GameCard("Dragon", CardValue.THREE, CardValue.SIX, CardValue.ONE, CardValue.EIGHT);
    gridWithoutHoles.setCell(firstCard, 1, 1);
    gridWithoutHoles.setCell(secondCard, 1, 1);  // Attempt to place another card in the same cell
  }

  @Test
  public void testIsGridFull() {
    // Fill all cells in gridWithoutHoles
    GameCard card = new GameCard("SkyWhale", CardValue.ONE, CardValue.TWO, CardValue.THREE, CardValue.FOUR);
    for (int row = 0; row < gridWithoutHoles.getRowCount(); row++) {
      for (int col = 0; col < gridWithoutHoles.getColCount(); col++) {
        gridWithoutHoles.setCell(card, row, col);
      }
    }
    Assert.assertTrue(gridWithoutHoles.isGridFull());
  }

  @Test
  public void testCopyGrid() {
    GameCard card = new GameCard("Angel", CardValue.SEVEN, CardValue.THREE, CardValue.FIVE, CardValue.NINE);
    gridWithoutHoles.setCell(card, 0, 0);
    GameGrid copiedGrid = gridWithoutHoles.copyGrid();

    Assert.assertEquals(card, copiedGrid.getCard(0, 0));
    Assert.assertEquals(gridWithoutHoles.countOccupiableCells(), copiedGrid.countOccupiableCells());
    Assert.assertNotSame(gridWithoutHoles, copiedGrid);  // Ensure it’s a new object
  }

  //TODO: Test all HumanPlayer behaviors

//  private HumanPlayer player;
//  private List<GameCard> initialHand;
//
//  @Before
//  public void setUp() {
//    player = new HumanPlayer();
//    initialHand = new ArrayList<>();
//    initialHand.add(new GameCard("Dragon", CardValue.FIVE, CardValue.SEVEN, CardValue.TWO, CardValue.THREE));
//    initialHand.add(new GameCard("Phoenix", CardValue.EIGHT, CardValue.TWO, CardValue.FIVE, CardValue.FOUR));
//  }
//
//  @Test
//  public void testSetHandValid() {
//    player.setHand(initialHand);
//    Assert.assertEquals(2, player.getHand().size());
//    Assert.assertEquals(initialHand.get(0), player.getHand().get(0));
//  }
//
//  @Test(expected = IllegalArgumentException.class)
//  public void testSetHandNullThrowsException() {
//    player.setHand(null);
//  }
//
//  @Test
//  public void testGetHandReturnsCopy() {
//    player.setHand(initialHand);
//    List<GameCard> handCopy = player.getHand();
//    handCopy.clear();
//    Assert.assertEquals(2, player.getHand().size()); // Ensure original hand remains unaffected
//  }
//
//  @Test
//  public void testRemoveCardFromHandValidIndex() {
//    player.setHand(initialHand);
//    GameCard removedCard = player.removeCardFromHand(0);
//    Assert.assertEquals(initialHand.get(0), removedCard);
//    Assert.assertEquals(1, player.getHand().size());
//  }
//
//  @Test(expected = IllegalArgumentException.class)
//  public void testRemoveCardFromHandInvalidIndexThrowsException() {
//    player.setHand(initialHand);
//    player.removeCardFromHand(5); // Invalid index
//  }
//
//  @Test
//  public void testGetCardsOnGridInitiallyEmpty() {
//    Assert.assertTrue(player.getCardsOnGrid().isEmpty());
//  }
//
//  @Test
//  public void testGetCardsOnGridModifiableList() {
//    GameCard cardOnGrid = new GameCard("SkyWhale", CardValue.TEN, CardValue.FOUR, CardValue.SIX, CardValue.TWO);
//    player.getCardsOnGrid().add(cardOnGrid); // Directly modifying for testing purpose
//    Assert.assertEquals(1, player.getCardsOnGrid().size());
//    Assert.assertEquals(cardOnGrid, player.getCardsOnGrid().get(0));
//  }
}