import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.io.File;
import java.util.Random;

import model.CardValue;
import model.ClassicThreeTriosModel;
import model.PlayerColor;
import model.ThreeTriosModel;
import controller.ConfigReader;
import utils.ModelStarter;

/**
 * Tests for behaviors of the ThreeTriosModel interface.
 */
public class ModelInterfaceTests {
  ThreeTriosModel model3By3;
  ThreeTriosModel modelGameOver;
  ThreeTriosModel gameStarted5By5;
  ThreeTriosModel modelNotStarted;
  File gridConfig3By3;
  File cardDatabase7Cards;
  File gridConfig5By5;
  File cardDatabase18Cards;

  @Before
  public void init() {
    gridConfig3By3 = new File("docs" + File.separator +
            "grid-three-by-three-holes-and-occupiable");
    cardDatabase7Cards = new File("docs" + File.separator +
            "card-database-seven-cards");
    model3By3 = new ClassicThreeTriosModel(
            ConfigReader.readGridConfig(gridConfig3By3),
            ConfigReader.readCardDatabase(cardDatabase7Cards),
            new Random(1));
    ModelStarter.startModel(model3By3);
    modelGameOver = new ClassicThreeTriosModel(
            ConfigReader.readGridConfig(gridConfig3By3),
            ConfigReader.readCardDatabase(cardDatabase7Cards),
            new Random(1));
    ModelStarter.startModel(modelGameOver);
    modelNotStarted = new ClassicThreeTriosModel(
            ConfigReader.readGridConfig(gridConfig3By3),
            ConfigReader.readCardDatabase(cardDatabase7Cards),
            new Random(1));
    gridConfig5By5 = new File("docs" + File.separator +
            "grid-five-by-five");
    cardDatabase18Cards = new File("docs" + File.separator +
            "card-database-eighteen-cards");
    gameStarted5By5 = new ClassicThreeTriosModel(
            ConfigReader.readGridConfig(gridConfig5By5),
            ConfigReader.readCardDatabase(cardDatabase18Cards),
            new Random(1));
    ModelStarter.startModel(gameStarted5By5);
    modelGameOver.playToGrid(0, 0, 1);
    modelGameOver.playToGrid( 0, 1, 1);
    modelGameOver.playToGrid(0, 2, 1);
  }

  @Test(expected = IllegalStateException.class)
  public void startGameAfterGameStarted() {
    // game already started checked before null checks so this is fine
    model3By3.startGame(null, null);
  }

  @Test(expected = IllegalArgumentException.class)
  public void startGameWithNullPlayer() {
    modelNotStarted.startGame(null, null);
  }

  // Ensure that playing to grid removes the appropriate card from the player's hand
  // and places it into the proper spot in the game grid
  @Test
  public void initialPlayToGrid() {
    model3By3.playToGrid(0, 0, 1);
    Assert.assertEquals(1, model3By3.getPlayerHand(PlayerColor.RED).size());
    Assert.assertNotNull(model3By3.getCardAt(0, 1));
    Assert.assertEquals(CardValue.TEN, model3By3.getCardAt(0, 1).north);
    Assert.assertEquals(CardValue.TWO, model3By3.getCardAt(0, 1).south);
    Assert.assertEquals(CardValue.FOUR, model3By3.getCardAt(0, 1).east);
    Assert.assertEquals(CardValue.FOUR, model3By3.getCardAt(0, 1).west);
  }

  @Test(expected = IllegalStateException.class)
  public void playToGridBeforeGameStarted() {
    modelNotStarted.playToGrid(0, 1, 1);
  }

  @Test(expected = IllegalStateException.class)
  public void playToGridAfterGameEnded() {
    modelGameOver.playToGrid( 0, 1, 1);
  }

  @Test(expected = IllegalArgumentException.class)
  public void invalidCardIdxPlayToGrid() {
    model3By3.playToGrid( 12, 1, 1);
  }

  @Test(expected = IllegalArgumentException.class)
  public void invalidRowPlayToGrid() {
    model3By3.playToGrid( 1, 20, 1);
  }

  @Test(expected = IllegalArgumentException.class)
  public void invalidColPlayToGrid() {
    model3By3.playToGrid( 1, 1, -5);
  }

  @Test(expected = IllegalStateException.class)
  public void playToHole() {
    model3By3.playToGrid(0, 0, 0);
  }

  @Test
  public void isGameOverTrue() {
    Assert.assertTrue(modelGameOver.isGameOver());
  }

  @Test
  public void isGameOverBeforeGameOver() {
    Assert.assertFalse(model3By3.isGameOver());
  }

  @Test(expected = IllegalStateException.class)
  public void winningPlayerBeforeEnd() {
    model3By3.winningPlayer();
  }

  // Ensure that when the blue player has more cards than the red player after the game
  // has ended, the color blue is returned by the winningPlayer method
  @Test
  public void winningPlayerBlue() {
    ThreeTriosModel modelBlueWin = new ClassicThreeTriosModel(
            ConfigReader.readGridConfig(gridConfig3By3),
            ConfigReader.readCardDatabase(cardDatabase7Cards),
            new Random(2));
    ModelStarter.startModel(modelBlueWin);
    modelBlueWin.playToGrid(0, 0, 1);
    modelBlueWin.playToGrid( 0, 1, 1);
    modelBlueWin.playToGrid(0, 2, 1);
    Assert.assertEquals(PlayerColor.BLUE, modelBlueWin.winningPlayer());
  }

  // Ensure that when the red player has more cards than the blue player after the game
  // has ended, the color red is returned by the winningPlayer method
  @Test
  public void winningPlayerRed() {
    ThreeTriosModel modelRedWin = new ClassicThreeTriosModel(
            ConfigReader.readGridConfig(gridConfig3By3),
            ConfigReader.readCardDatabase(cardDatabase7Cards),
            new Random(3));
    ModelStarter.startModel(modelRedWin);
    modelRedWin.playToGrid(1, 0, 1);
    modelRedWin.playToGrid( 1, 1, 1);
    modelRedWin.playToGrid(0, 2, 1);
    Assert.assertEquals(PlayerColor.RED, modelRedWin.winningPlayer());
  }

  // Ensure that when no battles are won throughout the entirety of the game,
  // winningPlayer returns null
  @Test
  public void winningPlayerTie() {
    ThreeTriosModel modelRedWin = new ClassicThreeTriosModel(
            ConfigReader.readGridConfig(gridConfig3By3),
            ConfigReader.readCardDatabase(cardDatabase7Cards),
            new Random(3));
    ModelStarter.startModel(modelRedWin);
    modelRedWin.playToGrid(0, 0, 1);
    modelRedWin.playToGrid( 0, 1, 1);
    modelRedWin.playToGrid(0, 2, 1);
    Assert.assertNull(modelRedWin.winningPlayer());
  }

  // Test that winningPlayer returns the right color after a lengthier game with
  // various cards flipped throughout comes to an end
  @Test
  public void fullGame3By3NoHoles() {
    File grid3By3NoHoles = new File("docs" + File.separator + "grid-all-occupiable");
    File cardDb10Cards = new File("docs" + File.separator + "card-database-ten-cards");
    ThreeTriosModel lengthyGame = new ClassicThreeTriosModel(
            ConfigReader.readGridConfig(grid3By3NoHoles),
            ConfigReader.readCardDatabase(cardDb10Cards),
            new Random(1));
    ModelStarter.startModel(lengthyGame);
    lengthyGame.playToGrid(0, 0, 0);
    lengthyGame.playToGrid( 0, 0, 1);
    lengthyGame.playToGrid(0, 1, 1);
    lengthyGame.playToGrid( 3, 2, 2);
    lengthyGame.playToGrid(2, 1, 2);
    lengthyGame.playToGrid( 1, 2, 1);
    lengthyGame.playToGrid(0, 0, 2);
    lengthyGame.playToGrid( 0, 2, 0);
    lengthyGame.playToGrid(0, 1, 0);
    Assert.assertEquals(PlayerColor.BLUE, lengthyGame.winningPlayer());
  }

  @Test
  public void getPlayerHandStartOfGame() {
    Assert.assertEquals(model3By3.getPlayerHand(PlayerColor.RED).size(),
            model3By3.getPlayerHand(PlayerColor.BLUE).size());
  }

  @Test
  public void getPlayerHandEmptyAfterFullGame() {
    Assert.assertEquals(0, modelGameOver.getPlayerHand(PlayerColor.RED).size());
    Assert.assertEquals(1, modelGameOver.getPlayerHand(PlayerColor.BLUE).size());
  }

  @Test(expected = IllegalArgumentException.class)
  public void getPlayerHandNullColor() {
    model3By3.getPlayerHand(null);
  }

  @Test
  public void mutatingGetPlayerHandResultNoEffectOnGame() {
    model3By3.getPlayerHand(PlayerColor.RED).addAll(
            model3By3.getPlayerHand(PlayerColor.BLUE));
    Assert.assertEquals(2, model3By3.getPlayerHand(PlayerColor.RED).size());
  }

  @Test
  public void getNumGridRows() {
    Assert.assertEquals(3, model3By3.getNumGridRows());
    Assert.assertEquals(5, gameStarted5By5.getNumGridRows());
  }

  @Test
  public void getNumGridCols() {
    Assert.assertEquals(3, model3By3.getNumGridCols());
    Assert.assertEquals(5, gameStarted5By5.getNumGridCols());
  }

  @Test(expected = IllegalArgumentException.class)
  public void getCardAtInvalidRowOrColumn() {
    model3By3.getCardAt(10, 0);
  }

  @Test
  public void getCurrentPlayer() {
    ThreeTriosModel model = new ClassicThreeTriosModel(
            ConfigReader.readGridConfig(gridConfig3By3),
            ConfigReader.readCardDatabase(cardDatabase7Cards),
            new Random(3));
    ModelStarter.startModel(model);
    Assert.assertEquals(PlayerColor.RED, model.getCurrentPlayer());
    model.playToGrid(0, 0, 1);
    Assert.assertEquals(PlayerColor.BLUE, model.getCurrentPlayer());
    model.playToGrid( 0, 1, 1);
    Assert.assertEquals(PlayerColor.RED, model.getCurrentPlayer());
  }

  @Test(expected = IllegalArgumentException.class)
  public void cardOwnerCardNotInGame() {
    model3By3.cardOwner(gameStarted5By5.getPlayerHand(PlayerColor.RED).get(0));
  }

  @Test
  public void cardOwner() {
    Assert.assertEquals(PlayerColor.RED,
            model3By3.cardOwner(model3By3.getPlayerHand(PlayerColor.RED).get(1)));
    Assert.assertEquals(PlayerColor.BLUE,
            model3By3.cardOwner(model3By3.getPlayerHand(PlayerColor.BLUE).get(0)));
    model3By3.playToGrid(0, 0, 1);
    Assert.assertEquals(PlayerColor.RED,
            model3By3.cardOwner(model3By3.getCardAt(0, 1)));
  }

  @Test(expected = IllegalArgumentException.class)
  public void isHoleInvalidRowOrCol() {
    model3By3.isHole(-1, 30);
  }

  @Test
  public void testIsHole() {
    Assert.assertTrue(model3By3.isHole(0, 0));
    Assert.assertTrue(model3By3.isHole(1, 0));
    Assert.assertTrue(model3By3.isHole(0, 2));
  }

  @Test
  public void testIsNotHole() {
    Assert.assertFalse(model3By3.isHole(0, 1));
    Assert.assertFalse(model3By3.isHole(1, 1));
    Assert.assertFalse(model3By3.isHole(2, 1));
  }

  @Test
  public void howManyFlipsNoFlips() {
    model3By3.playToGrid(0, 1, 1);
    Assert.assertEquals(0, model3By3.howManyFlips(1, 0, 1));
  }

  @Test
  public void howManyFlipsGreaterThanZero() {
    model3By3.playToGrid(1, 1, 1);
    Assert.assertEquals(1, model3By3.howManyFlips(0, 2, 1));
  }

  @Test
  public void howManyFlipsLargeGame() {
    File grid3By3NoHoles = new File("docs" + File.separator + "grid-all-occupiable");
    File cardDb10Cards = new File("docs" + File.separator + "card-database-ten-cards");
    ThreeTriosModel largeGame = new ClassicThreeTriosModel(
            ConfigReader.readGridConfig(grid3By3NoHoles),
            ConfigReader.readCardDatabase(cardDb10Cards),
            new Random(1));
    ModelStarter.startModel(largeGame);
    largeGame.playToGrid(0, 0, 0);
    largeGame.playToGrid( 0, 0, 1);
    largeGame.playToGrid(0, 1, 1);
    largeGame.playToGrid( 3, 2, 2);
    largeGame.playToGrid(2, 1, 2);
    Assert.assertEquals(2, largeGame.howManyFlips(0, 0, 2));
  }

  @Test
  public void howManyFlipsDoesNotMutateState() {
    model3By3.playToGrid(1, 1, 1);
    model3By3.howManyFlips(0, 2, 1);
    Assert.assertNull(model3By3.getCardAt(2, 1));
  }

  @Test
  public void isValidMove() {
    Assert.assertTrue(model3By3.isValidMove(0, 1, 1));
  }

  @Test
  public void notValidMoveHole() {
    Assert.assertFalse(model3By3.isValidMove(0, 1, 2));
  }

  @Test
  public void notValidMoveOutOfBounds() {
    Assert.assertFalse(model3By3.isValidMove(0, 5, 1));
  }

  @Test
  public void notValidMoveAlreadyOccupied() {
    model3By3.playToGrid(0, 1, 1);
    Assert.assertFalse(model3By3.isValidMove(0, 1, 1));
  }

  @Test
  public void notValidMoveInvalidIdxForHand() {
    Assert.assertFalse(model3By3.isValidMove(12, 1, 1));
  }

}
