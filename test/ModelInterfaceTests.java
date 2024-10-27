import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;

import model.ClassicThreeTriosModel;
import model.GameCard;
import model.GameGrid;
import model.ThreeTriosModel;
import player.HumanPlayer;
import player.Player;

/**
 * Tests for behaviors of the ThreeTriosModel interface.
 */
public class ModelInterfaceTests {

  ThreeTriosModel<GameCard> modelStarted3By3;

  @Before
  public void init() {
    modelStarted3By3 = new ClassicThreeTriosModel();
    String gridConfig = "docs" + File.separator + "gridconfig";
    String cardDatabase = "docs" + File.separator + "carddatabase";
    modelStarted3By3.startGame(new File(gridConfig), new File(cardDatabase));
  }

  @Test
  public void testValidStartGame() {
    Assert.assertEquals(3, modelStarted3By3.getGameGrid().length);
    Assert.assertEquals(3, modelStarted3By3.getGameGrid()[0].length);
    Assert.assertEquals(2, modelStarted3By3.getPlayerHand(Color.RED).size());
    Assert.assertEquals(2, modelStarted3By3.getPlayerHand(Color.BLUE).size());
  }

  // Need to test further to really make sure that the right card is being played, also
  // noticed that the hand holds different cards with each run of the test, not sure why
  // this is happening
  @Test
  public void testInitialPlayToGrid() {
    modelStarted3By3.playToGrid(Color.RED, 0, 0, 1);
    Assert.assertEquals(1, modelStarted3By3.getPlayerHand(Color.RED).size());
    Assert.assertTrue(modelStarted3By3.getGameGrid()[0][1] != null);
  }
}
