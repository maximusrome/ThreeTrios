import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.awt.Color;
import java.io.File;
import java.util.Random;

import model.CardValue;
import model.ClassicThreeTriosModel;
import model.ThreeTriosModel;

/**
 * Tests for behaviors of the ThreeTriosModel interface.
 */
public class ModelInterfaceTests {

  ThreeTriosModel modelStarted3By3;
  ThreeTriosModel modelGameOver;
  ThreeTriosModel modelNotStarted;
  ThreeTriosModel gameStarted5By5;
  File gridConfig3By3;
  File cardDatabase7Cards;
  File gridConfig5By5;
  File cardDatabase18Cards;

  @Before
  public void init() {
    modelStarted3By3 = new ClassicThreeTriosModel(new Random(1));
    modelGameOver = new ClassicThreeTriosModel(new Random(1));
    modelNotStarted = new ClassicThreeTriosModel();
    gameStarted5By5 = new ClassicThreeTriosModel(new Random(1));
    gridConfig5By5 = new File("docs" + File.separator +
            "grid-five-by-five");
    cardDatabase18Cards = new File("docs" + File.separator +
            "card-database-eighteen-cards");
    gameStarted5By5.startGame(gridConfig5By5, cardDatabase18Cards);
    gridConfig3By3 = new File("docs" + File.separator +
            "grid-three-by-three-holes-and-occupiable");
    cardDatabase7Cards = new File("docs" + File.separator +
            "card-database-seven-cards");
    modelStarted3By3.startGame(gridConfig3By3, cardDatabase7Cards);
    modelGameOver.startGame(gridConfig3By3, cardDatabase7Cards);
    modelGameOver.playToGrid(0, 0, 1);
    modelGameOver.playToGrid( 0, 1, 1);
    modelGameOver.playToGrid(0, 2, 1);
  }

  // Ensures that a valid call to startGame initializes the game grid and player's hands properly
  @Test
  public void validStartGame() {
    Assert.assertEquals(3, modelStarted3By3.getNumGridRows());
    Assert.assertEquals(3, modelStarted3By3.getNumGridCols());
    Assert.assertEquals(2, modelStarted3By3.getPlayerHand(Color.RED).size());
    Assert.assertEquals(2, modelStarted3By3.getPlayerHand(Color.BLUE).size());
  }

  @Test(expected = IllegalStateException.class)
  public void startGameTwice() {
    modelStarted3By3.startGame(gridConfig3By3, cardDatabase7Cards);
  }

  @Test(expected = IllegalStateException.class)
  public void startGameAfterGameEnded() {
    modelGameOver.startGame(gridConfig3By3, cardDatabase7Cards);
  }

  @Test(expected = IllegalArgumentException.class)
  public void startGameNullFiles() {
    modelNotStarted.startGame(null, null);
  }

  // Ensures that when the files passed to startGame do not follow the appropriate format
  // an IllegalArgumentException is thrown
  @Test(expected = IllegalArgumentException.class)
  public void startGameBadFileFormatting() {
    File badFormat = new File("docs" + File.separator +
            "bad-format");
    modelNotStarted.startGame(badFormat, badFormat);
  }

  // Ensures that an IllegalArgumentException is thrown when the given grid-config file is
  // properly formatted but produces a grid with an even number of cells
  @Test(expected = IllegalArgumentException.class)
  public void startGameGridWithEvenNumCells() {
    File badGrid = new File("docs" + File.separator + "grid-even-num-cells");
    modelNotStarted.startGame(badGrid, cardDatabase7Cards);
  }

  // Ensures that an IllegalArgumentException is thrown when the given card-database file
  // is properly formatted but does not produce enough cards to fill each player's hand as well
  // as all occupiable cells in the game grid
  @Test(expected = IllegalArgumentException.class)
  public void startGameNotEnoughCardsInDatabase() {
    File badCardDb = new File("docs" + File.separator + "card-database-three-cards");
    modelNotStarted.startGame(gridConfig3By3, badCardDb);
  }

  // Ensure that playing to grid removes the appropriate card from the player's hand
  // and places it into the proper spot in the game grid
  @Test
  public void initialPlayToGrid() {
    modelStarted3By3.playToGrid(0, 0, 1);
    Assert.assertEquals(1, modelStarted3By3.getPlayerHand(Color.RED).size());
    Assert.assertNotNull(modelStarted3By3.getCardAt(0, 1));
    Assert.assertEquals(CardValue.TEN, modelStarted3By3.getCardAt(0, 1).north);
    Assert.assertEquals(CardValue.TWO, modelStarted3By3.getCardAt(0, 1).south);
    Assert.assertEquals(CardValue.FOUR, modelStarted3By3.getCardAt(0, 1).east);
    Assert.assertEquals(CardValue.FOUR, modelStarted3By3.getCardAt(0, 1).west);
  }

  @Test(expected = IllegalStateException.class)
  public void gameNotStartedPlayToGrid() {
    modelNotStarted.playToGrid(0, 0, 0);
  }

  @Test(expected = IllegalStateException.class)
  public void playToGridAfterGameEnded() {
    modelGameOver.playToGrid( 0, 1, 1);
  }

  @Test(expected = IllegalArgumentException.class)
  public void invalidCardIdxPlayToGrid() {
    modelStarted3By3.playToGrid( 12, 1, 1);
  }

  @Test(expected = IllegalArgumentException.class)
  public void invalidRowPlayToGrid() {
    modelStarted3By3.playToGrid( 1, 20, 1);
  }

  @Test(expected = IllegalArgumentException.class)
  public void invalidColPlayToGrid() {
    modelStarted3By3.playToGrid( 1, 1, -5);
  }

  @Test(expected = IllegalStateException.class)
  public void playToHole() {
    modelStarted3By3.playToGrid(0, 0, 0);
  }

  @Test
  public void isGameOverTrue() {
    Assert.assertTrue(modelGameOver.isGameOver());
  }

  @Test(expected = IllegalStateException.class)
  public void isGameOverBeforeGameStart() {
    modelNotStarted.isGameOver();
  }

  @Test
  public void isGameOverBeforeGameOver() {
    Assert.assertFalse(modelStarted3By3.isGameOver());
  }

  @Test(expected = IllegalStateException.class)
  public void winningPlayerBeforeStart() {
    modelNotStarted.winningPlayer();
  }

  @Test(expected = IllegalStateException.class)
  public void winningPlayerBeforeEnd() {
    modelStarted3By3.winningPlayer();
  }

  // Ensure that when the blue player has more cards than the red player after the game
  // has ended, the color blue is returned by the winningPlayer method
  @Test
  public void winningPlayerBlue() {
    ThreeTriosModel modelBlueWin = new ClassicThreeTriosModel(new Random(2));
    modelBlueWin.startGame(gridConfig3By3, cardDatabase7Cards);
    modelBlueWin.playToGrid(0, 0, 1);
    modelBlueWin.playToGrid( 0, 1, 1);
    modelBlueWin.playToGrid(0, 2, 1);
    Assert.assertEquals(Color.BLUE, modelBlueWin.winningPlayer());
  }

  // Ensure that when the red player has more cards than the blue player after the game
  // has ended, the color red is returned by the winningPlayer method
  @Test
  public void winningPlayerRed() {
    ThreeTriosModel modelRedWin = new ClassicThreeTriosModel(new Random(3));
    modelRedWin.startGame(gridConfig3By3, cardDatabase7Cards);
    modelRedWin.playToGrid(1, 0, 1);
    modelRedWin.playToGrid( 1, 1, 1);
    modelRedWin.playToGrid(0, 2, 1);
    Assert.assertEquals(Color.RED, modelRedWin.winningPlayer());
  }

  // Ensure that when no battles are won throughout the entirety of the game,
  // winningPlayer returns null
  @Test
  public void winningPlayerTie() {
    ThreeTriosModel modelRedWin = new ClassicThreeTriosModel(new Random(3));
    modelRedWin.startGame(gridConfig3By3, cardDatabase7Cards);
    modelRedWin.playToGrid(0, 0, 1);
    modelRedWin.playToGrid( 0, 1, 1);
    modelRedWin.playToGrid(0, 2, 1);
    Assert.assertNull(modelRedWin.winningPlayer());
  }

  // Test that winningPlayer returns the right color after a lengthier game with
  // various cards flipped throughout comes to an end
  @Test
  public void fullGame3By3NoHoles() {
    ThreeTriosModel lengthyGame = new ClassicThreeTriosModel(new Random(1));
    File grid3By3NoHoles = new File("docs" + File.separator + "grid-all-occupiable");
    File cardDb10Cards = new File("docs" + File.separator + "card-database-ten-cards");
    lengthyGame.startGame(grid3By3NoHoles, cardDb10Cards);
    lengthyGame.playToGrid(0, 0, 0);
    lengthyGame.playToGrid( 0, 0, 1);
    lengthyGame.playToGrid(0, 1, 1);
    lengthyGame.playToGrid( 3, 2, 2);
    lengthyGame.playToGrid(2, 1, 2);
    lengthyGame.playToGrid( 1, 2, 1);
    lengthyGame.playToGrid(0, 0, 2);
    lengthyGame.playToGrid( 0, 2, 0);
    lengthyGame.playToGrid(0, 1, 0);
    Assert.assertNull(lengthyGame.winningPlayer());
  }

  @Test
  public void getPlayerHandStartOfGame() {
    Assert.assertEquals(modelStarted3By3.getPlayerHand(Color.RED).size(),
            modelStarted3By3.getPlayerHand(Color.BLUE).size());
  }

  @Test
  public void getPlayerHandEmptyAfterFullGame() {
    Assert.assertEquals(0, modelGameOver.getPlayerHand(Color.RED).size());
    Assert.assertEquals(1, modelGameOver.getPlayerHand(Color.BLUE).size());
  }

  @Test(expected = IllegalStateException.class)
  public void getPlayerHandBeforeGameStart() {
    modelNotStarted.getPlayerHand(Color.RED);
  }

  @Test(expected = IllegalArgumentException.class)
  public void getPlayerHandNullColor() {
    modelStarted3By3.getPlayerHand(null);
  }

  @Test(expected = IllegalArgumentException.class)
  public void getPlayerHandColorNotRedOrBlue() {
    modelStarted3By3.getPlayerHand(Color.ORANGE);
  }

  @Test
  public void mutatingGetPlayerHandResultNoEffectOnGame() {
    modelStarted3By3.getPlayerHand(Color.RED).addAll(modelStarted3By3.getPlayerHand(Color.BLUE));
    Assert.assertEquals(2, modelStarted3By3.getPlayerHand(Color.RED).size());
  }

  @Test
  public void getNumGridRows() {
    Assert.assertEquals(3, modelStarted3By3.getNumGridRows());
    Assert.assertEquals(5, gameStarted5By5.getNumGridRows());
  }

  @Test(expected = IllegalStateException.class)
  public void getNumGridRowsBeforeGameStart() {
    modelNotStarted.getNumGridRows();
  }

  @Test
  public void getNumGridCols() {
    Assert.assertEquals(3, modelStarted3By3.getNumGridCols());
    Assert.assertEquals(5, gameStarted5By5.getNumGridCols());
  }

  @Test(expected = IllegalStateException.class)
  public void getNumGridColsBeforeGameStart() {
    modelNotStarted.getNumGridCols();
  }

  @Test(expected = IllegalStateException.class)
  public void getCardAtBeforeGameStart() {
    modelNotStarted.getCardAt(0, 0);
  }

  @Test(expected = IllegalArgumentException.class)
  public void getCardAtInvalidRowOrColumn() {
    modelStarted3By3.getCardAt(10, 0);
  }

  @Test(expected = IllegalStateException.class)
  public void getCurrentPlayerBeforeGameStart() {
    modelNotStarted.getCurrentPlayer();
  }

  @Test
  public void getCurrentPlayer() {
    ThreeTriosModel model = new ClassicThreeTriosModel(new Random(3));
    model.startGame(gridConfig3By3, cardDatabase7Cards);
    Assert.assertEquals(Color.RED, model.getCurrentPlayer());
    model.playToGrid(0, 0, 1);
    Assert.assertEquals(Color.BLUE, model.getCurrentPlayer());
    model.playToGrid( 0, 1, 1);
    Assert.assertEquals(Color.RED, model.getCurrentPlayer());
    model.playToGrid(0, 2, 1);
    Assert.assertEquals(Color.BLUE, model.getCurrentPlayer());
  }
  
  @Test(expected = IllegalStateException.class)
  public void cardOwnerBeforeGameStart() {
    modelNotStarted.cardOwner(modelStarted3By3.getCardAt(0, 0));
  }

  @Test(expected = IllegalArgumentException.class)
  public void cardOwnerCardNotInGame() {
    modelStarted3By3.cardOwner(gameStarted5By5.getPlayerHand(Color.RED).get(0));
  }

  @Test
  public void cardOwner() {
    Assert.assertEquals(Color.RED,
            modelStarted3By3.cardOwner(modelStarted3By3.getPlayerHand(Color.RED).get(1)));
    Assert.assertEquals(Color.BLUE,
            modelStarted3By3.cardOwner(modelStarted3By3.getPlayerHand(Color.BLUE).get(0)));
    modelStarted3By3.playToGrid(0, 0, 1);
    Assert.assertEquals(Color.RED,
            modelStarted3By3.cardOwner(modelStarted3By3.getCardAt(0, 1)));
  }

  @Test(expected = IllegalStateException.class)
  public void isHoleBeforeGameStart() {
    modelNotStarted.isHole(0, 0);
  }

  @Test(expected = IllegalArgumentException.class)
  public void isHoleInvalidRowOrCol() {
    modelStarted3By3.isHole(-1, 30);
  }

  @Test
  public void testIsHole() {
    Assert.assertTrue(modelStarted3By3.isHole(0, 0));
    Assert.assertTrue(modelStarted3By3.isHole(1, 0));
    Assert.assertTrue(modelStarted3By3.isHole(0, 2));
  }

  @Test
  public void testIsNotHole() {
    Assert.assertFalse(modelStarted3By3.isHole(0, 1));
    Assert.assertFalse(modelStarted3By3.isHole(1, 1));
    Assert.assertFalse(modelStarted3By3.isHole(2, 1));
  }

}
