package utils;

import controller.ClassicThreeTriosController;
import controller.ThreeTriosController;
import mocks.DoNothingView;
import model.PlayerColor;
import model.ThreeTriosModel;
import player.HumanPlayer;

/**
 * Behaviors for using a model's startGame method to initiate a game of ThreeTrios.
 */
public class ModelStarter {

  /**
   * Uses the given model's startGame method with some default values to initiate a
   * game of ThreeTrios. Both player's will be human players, whose respective views
   * do not render anything on the screen.
   * @param model the model whose game is to be initiated
   */
  public static void startModel(ThreeTriosModel model) {
    ThreeTriosController player1 = new ClassicThreeTriosController(
            new HumanPlayer(PlayerColor.RED), model, new DoNothingView());
    ThreeTriosController player2 = new ClassicThreeTriosController(
            new HumanPlayer(PlayerColor.BLUE), model, new DoNothingView());
    model.startGame(player1, player2);
  }
}
