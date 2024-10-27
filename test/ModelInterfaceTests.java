import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.awt.*;
import java.io.File;

import model.ClassicThreeTriosModel;
import model.ThreeTriosModel;


/**
 * Tests for behaviors of the ThreeTriosModel interface.
 */
public class ModelInterfaceTests {

  ThreeTriosModel modelStarted3By3;
  ThreeTriosModel modelNotStarted;
  File gridConfig3By3;
  File cardDatabase7Cards;

  @Before
  public void init() {
    modelStarted3By3 = new ClassicThreeTriosModel();
    modelNotStarted = new ClassicThreeTriosModel();
    gridConfig3By3 = new File("docs" + File.separator +
            "grid-three-by-three-holes-and-occupiable");
    cardDatabase7Cards = new File("docs" + File.separator +
            "card-database-seven-cards");
    modelStarted3By3.startGame(gridConfig3By3, cardDatabase7Cards);
  }

  // Ensures that a valid call to startGame initializes the game grid and player's hands properly
  @Test
  public void validStartGame() {
    Assert.assertEquals(3, modelStarted3By3.getGameGrid().length);
    Assert.assertEquals(3, modelStarted3By3.getGameGrid()[0].length);
    Assert.assertEquals(2, modelStarted3By3.getPlayerHand(Color.RED).size());
    Assert.assertEquals(2, modelStarted3By3.getPlayerHand(Color.BLUE).size());
  }

  @Test(expected = IllegalStateException.class)
  public void startGameTwice() {
    modelStarted3By3.startGame(gridConfig3By3, cardDatabase7Cards);
  }

  //TODO: Test startGame after game has ended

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

  // Need to test further to really make sure that the right card is being played, also
  // noticed that the hand holds different cards with each run of the test due to shuffling,
  // so it would be nice to have a method that takes in a random object for predictability
  @Test
  public void initialPlayToGrid() {
    modelStarted3By3.playToGrid(Color.RED, 0, 0, 1);
    Assert.assertEquals(1, modelStarted3By3.getPlayerHand(Color.RED).size());
    Assert.assertTrue(modelStarted3By3.getGameGrid()[0][1] != null);
  }
}
