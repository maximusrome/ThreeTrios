package mocks;

import java.io.File;
import java.util.List;

import controller.ClassicThreeTriosController;
import controller.ConfigReader;
import controller.ThreeTriosController;
import model.CellType;
import model.ClassicThreeTriosModel;
import model.PlayerColor;
import model.ThreeTriosModel;
import player.HumanPlayer;

/**
 * A mock whose howManyFlips method always returns 0. Each time howManyFlips is called,
 * calls playToGrid on an adjacent model to keep track of which moves have already been made.
 */
public class ZeroFlipsModelMock extends ClassicThreeTriosModel {
  private File gridConfig3By3 = new File("docs" + File.separator +
          "grid-all-occupiable");
  private File cardDatabaseTenCards = new File("docs" + File.separator +
          "card-database-ten-cards");
  private ThreeTriosModel forErrors = new ClassicThreeTriosModel(
          ConfigReader.readGridConfig(gridConfig3By3),
          ConfigReader.readCardDatabase(cardDatabaseTenCards));

  private void startModel(ThreeTriosModel model) {
    ThreeTriosController player1 = new ClassicThreeTriosController(
            new HumanPlayer(PlayerColor.RED), model, new DoNothingView());
    ThreeTriosController player2 = new ClassicThreeTriosController(
            new HumanPlayer(PlayerColor.BLUE), model, new DoNothingView());
    model.startGame(player1, player2);
  }

  public ZeroFlipsModelMock(CellType[][] gridCells, List<String> cards) {
    super(gridCells, cards);
    startModel(forErrors);
  }

  @Override
  public int howManyFlips(int cardIdxInHand, int row, int col) {
    try {
      forErrors.howManyFlips(cardIdxInHand, row, col);
      return 0;
    } catch (IllegalArgumentException | IllegalStateException e) {
      throw e;
    }
  }

  public void playToAdjacent(int cardIdxInHand, int row, int col) {
    forErrors.playToGrid(cardIdxInHand, row, col);
  }
}
