import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.awt.*;
import java.io.File;

import model.CardValue;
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
    Assert.assertEquals(3, modelStarted3By3.getGameGrid().getRowCount());
    Assert.assertEquals(3, modelStarted3By3.getGameGrid().getColCount());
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

  // Need to use some sort of seeded model here to predict values.
  @Test
  public void initialPlayToGrid() {
    modelStarted3By3.playToGrid(Color.RED, 0, 0, 1);
    Assert.assertEquals(1, modelStarted3By3.getPlayerHand(Color.RED).size());
    Assert.assertNotNull(modelStarted3By3.getGameGrid().getCard(0, 1));
    Assert.assertEquals(CardValue.ONE, modelStarted3By3.getGameGrid().getCard(0, 1).north);
    Assert.assertEquals(CardValue.ONE, modelStarted3By3.getGameGrid().getCard(0, 1).south);
    Assert.assertEquals(CardValue.ONE, modelStarted3By3.getGameGrid().getCard(0, 1).east);
    Assert.assertEquals(CardValue.ONE, modelStarted3By3.getGameGrid().getCard(0, 1).west);
  }
}
