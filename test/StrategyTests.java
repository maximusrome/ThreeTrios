import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

import mocks.LiarFlipsModelMock;
import mocks.LogCellsInspectedModelMock;
import mocks.ZeroFlipsModelMock;
import model.ThreeTriosModel;
import model.ClassicThreeTriosModel;
import controller.ConfigReader;
import strategy.MostFlips;
import strategy.Move;
import strategy.PlayToCorner;
import view.ClassicThreeTriosTextView;
import view.ThreeTriosView;

/**
 * Tests for behaviors of the ThreeTriosModel interface.
 */
public class StrategyTests {
  private ThreeTriosModel modelLimitedOptions;
  private ThreeTriosModel modelAllOccupiable;
  private MostFlips mostFlipsStrat;
  private PlayToCorner cornerStrat;
  private File gridConfig3By3;
  private File cardDatabaseTenCards;

  @Before
  public void init() {
    gridConfig3By3 = new File("docs" + File.separator +
            "grid-all-occupiable");
    cardDatabaseTenCards = new File("docs" + File.separator +
            "card-database-ten-cards");
    modelAllOccupiable = new ClassicThreeTriosModel(
            ConfigReader.readGridConfig(gridConfig3By3),
            ConfigReader.readCardDatabase(cardDatabaseTenCards), new Random(1));
    File gridConfig3By3Limited = new File("docs" + File.separator +
            "grid-three-by-three-holes-and-occupiable");
    File cardDatabaseSevenCards = new File("docs" + File.separator +
            "card-database-seven-cards");
    modelLimitedOptions = new ClassicThreeTriosModel(
            ConfigReader.readGridConfig(gridConfig3By3Limited),
            ConfigReader.readCardDatabase(cardDatabaseSevenCards), new Random(2));
    mostFlipsStrat = new MostFlips();
    cornerStrat = new PlayToCorner();

  }

  @Test
  public void mostFlipsStrategyGameOver() {
    modelLimitedOptions.playToGrid(0, 0, 1);
    modelLimitedOptions.playToGrid(0, 1, 1);
    modelLimitedOptions.playToGrid(0, 2, 1);
    Assert.assertNull(mostFlipsStrat.chooseMove(modelLimitedOptions));
  }

  @Test
  public void mostFlipsChoosesFirstCardIfNoFlipsAcrossBoard() {
    modelAllOccupiable.playToGrid(4, 0, 0);
    modelAllOccupiable.playToGrid(3, 2, 0);
    Assert.assertEquals(new Move(0, 0, 1), mostFlipsStrat.chooseMove(modelLimitedOptions));
  }

  @Test
  public void mostFlipsChoosesCardNotFirstInHand() {
    modelLimitedOptions.playToGrid(1, 2, 1);
    Assert.assertEquals(new Move(1, 1, 1), mostFlipsStrat.chooseMove(modelLimitedOptions));
  }

  @Test
  public void mostFlipsChoosesUpperLeftMostIfNothing() {
    ThreeTriosModel mock = new ZeroFlipsModelMock(
            ConfigReader.readGridConfig(gridConfig3By3),
            ConfigReader.readCardDatabase(cardDatabaseTenCards));
    Move move = new Move(0, 0, 0);
    for (int row = 0; row < mock.getNumGridRows(); row++) {
      for (int col = 0; col < mock.getNumGridCols(); col++) {
        checkMove(mock, move, 0, row, col);
      }
    }
  }

  @Test
  public void ensureMostFlipsChecksAllCells() {
    ThreeTriosModel mock = new LogCellsInspectedModelMock(
            ConfigReader.readGridConfig(gridConfig3By3),
            ConfigReader.readCardDatabase(cardDatabaseTenCards));
    List<String> logs = new ArrayList<String>();
    String directory = "docs" + File.separator + "strategy-transcript";
    try (FileWriter writer = new FileWriter(directory)) {
      // Clears transcript
    } catch (IOException e) {
      System.err.println("Failed to clear file: " + e.getMessage());
    }
    mostFlipsStrat.chooseMove(mock);
    try (Scanner scanner = new Scanner(new File(directory))) {
      while (scanner.hasNextLine()) {
        logs.add(scanner.nextLine());
      }
    } catch (FileNotFoundException e) {
      Assert.fail();
    }
    Assert.assertTrue(logs.containsAll(new ArrayList<String>(
            Arrays.asList("Cell inspected: 0 0", "Cell inspected: 0 1",
                    "Cell inspected: 0 2", "Cell inspected: 1 0",
                    "Cell inspected: 1 1", "Cell inspected: 1 2",
                    "Cell inspected: 2 0", "Cell inspected: 2 1",
                    "Cell inspected: 2 2"))));
  }

  private void checkMove(ThreeTriosModel mock, Move move, int cardIdx, int row, int col) {
    move = mostFlipsStrat.chooseMove(mock);
    Assert.assertEquals(new Move(cardIdx, row, col), move);
    mock.playToGrid(move.cardIdxInHand, move.row, move.col);
    ((ZeroFlipsModelMock) mock).playToAdjacent(move.cardIdxInHand, move.row, move.col);
  }

  @Test
  public void mostFlipsChoosesMostValuableLocation() {
    ThreeTriosModel mock = new LiarFlipsModelMock(
            ConfigReader.readGridConfig(gridConfig3By3),
            ConfigReader.readCardDatabase(cardDatabaseTenCards));
    Assert.assertEquals(new Move(0, 1, 1), mostFlipsStrat.chooseMove(mock));
  }

  @Test
  public void playToCornerChoosesTopLeft() {
    Assert.assertEquals(0, cornerStrat.chooseMove(modelAllOccupiable).row);
    Assert.assertEquals(0, cornerStrat.chooseMove(modelAllOccupiable).col);
  }

  @Test
  public void playToCornerChoosesTopRight() {
    modelAllOccupiable.playToGrid(0, 0, 0);
    Assert.assertEquals(0, cornerStrat.chooseMove(modelAllOccupiable).row);
    Assert.assertEquals(2, cornerStrat.chooseMove(modelAllOccupiable).col);
  }

  @Test
  public void playToCornerChoosesBottomLeft() {
    modelAllOccupiable.playToGrid(0, 0 ,0);
    modelAllOccupiable.playToGrid(0, 0 ,2);
    Assert.assertEquals(2, cornerStrat.chooseMove(modelAllOccupiable).row);
    Assert.assertEquals(0, cornerStrat.chooseMove(modelAllOccupiable).col);
  }

  @Test
  public void playToCornerChoosesBottomRight() {
    modelAllOccupiable.playToGrid(0, 0 ,0);
    modelAllOccupiable.playToGrid(0, 0 ,2);
    modelAllOccupiable.playToGrid(0, 2, 0);
    Assert.assertEquals(2, cornerStrat.chooseMove(modelAllOccupiable).row);
    Assert.assertEquals(2, cornerStrat.chooseMove(modelAllOccupiable).col);
  }

  @Test
  public void playToCornerDefaultsToUpperMostLeftMostIfNoAvailableCorner() {
    modelAllOccupiable.playToGrid(0, 0 ,0);
    modelAllOccupiable.playToGrid(0, 0 ,2);
    modelAllOccupiable.playToGrid(0, 2, 0);
    modelAllOccupiable.playToGrid(0, 2, 2);
    Assert.assertEquals(0, cornerStrat.chooseMove(modelAllOccupiable).row);
    Assert.assertEquals(1, cornerStrat.chooseMove(modelAllOccupiable).col);
  }

  @Test
  public void playToCornerChoosesHardestCardToFlip() {
    //TODO: Finish this
  }

  @Test
  public void playToCornerDefaultsToFirstCard() {
    //TODO: Finish this - will require a mock
  }

  // Temporary function - very helpful
  private void printGameState(ThreeTriosModel model) {
    ThreeTriosView view = new ClassicThreeTriosTextView(model, System.out);
    System.out.println(view);
  }

  //TODO: Test UpperMostLeftMost

  //TODO: Test PromptUser

}
