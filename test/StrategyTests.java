import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.io.File;

import mocks.ZeroFlipsModelMock;
import model.ThreeTriosModel;
import model.ClassicThreeTriosModel;
import controller.ConfigReader;
import strategy.MostFlips;
import strategy.Move;
import view.ClassicThreeTriosTextView;
import view.ThreeTriosView;

/**
 * Tests for behaviors of the ThreeTriosModel interface.
 */
public class StrategyTests {
  private ThreeTriosModel modelLimitedOptions;
  private ThreeTriosModel modelAllOccupiable;
  private MostFlips mostFlipsStrat;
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
            ConfigReader.readCardDatabase(cardDatabaseTenCards));
    File gridConfig3By3Limited = new File("docs" + File.separator +
            "grid-three-by-three-holes-and-occupiable");
    File cardDatabaseSevenCards = new File("docs" + File.separator +
            "card-database-seven-cards");
    modelLimitedOptions = new ClassicThreeTriosModel(
            ConfigReader.readGridConfig(gridConfig3By3Limited),
            ConfigReader.readCardDatabase(cardDatabaseSevenCards));
    mostFlipsStrat = new MostFlips();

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

  private void checkMove(ThreeTriosModel mock, Move move, int cardIdx, int row, int col) {
    move = mostFlipsStrat.chooseMove(mock);
    Assert.assertTrue(new Move(cardIdx, row, col).equals(move));
    mock.playToGrid(move.cardIdxInHand, move.row, move.col);
    ((ZeroFlipsModelMock) mock).playToAdjacent(move.cardIdxInHand, move.row, move.col);
  }

  @Test
  public void mostFlipsStrategyNoCardsPlayedYet() {
    Assert.assertTrue(new Move(0, 0, 1).equals(mostFlipsStrat.chooseMove(modelLimitedOptions)));
  }

  // Only works sometimes?
  // Sometimes chooses the first card in hand, other times not...
  @Test
  public void mostFlipsStrategyPicksMostFlips() {
    modelLimitedOptions.playToGrid(1, 0, 1);
    Assert.assertTrue(new Move(0, 1, 1).equals(mostFlipsStrat.chooseMove(modelLimitedOptions)));
  }

  private void printGameState(ThreeTriosModel model) {
    ThreeTriosView view = new ClassicThreeTriosTextView(model, System.out);
    System.out.println(view);
  }

}
