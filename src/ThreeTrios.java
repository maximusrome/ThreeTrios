import java.io.File;

import controller.ClassicThreeTriosController;
import model.ClassicThreeTriosModel;
import controller.ConfigReader;
import model.PlayerColor;
import player.HumanPlayer;
import player.Player;
import player.PlayerFactory;
import view.ClassicThreeTriosGUI;
import view.ClassicThreeTriosGUIWithHints;

/**
 * Main method for running a game of ThreeTrios.
 */
public class ThreeTrios {

  /**
   * Runs the game with a 5x5 grid layout including both occupiable cells and holes.
   * @param args arguments for main
   */
  public static void main(String[] args) {
    File gridConfig5By5 = new File("docs" + File.separator
            + "grid-five-by-five");
    File cardDatabase18Cards = new File("docs" + File.separator
            + "card-database-eighteen-cards");
    ClassicThreeTriosModel model = new ClassicThreeTriosModel(
            ConfigReader.readGridConfig(gridConfig5By5),
            ConfigReader.readCardDatabase(cardDatabase18Cards));
    ClassicThreeTriosController player1Controller;
    ClassicThreeTriosController player2Controller =
            new ClassicThreeTriosController(new HumanPlayer(PlayerColor.BLUE), model,
                    new ClassicThreeTriosGUI(model));
    Player player1;
    Player player2;
    PlayerFactory.PlayerType player1Type;
    PlayerFactory.PlayerType player2Type;
    if (args.length > 0) {
      try  {
        player1Type = PlayerFactory.PlayerType.valueOf(args[0].toUpperCase());
        player1 = PlayerFactory.createPlayer(player1Type, PlayerColor.RED);
        player1Controller =
                new ClassicThreeTriosController(player1, model, new ClassicThreeTriosGUIWithHints(
                        new ClassicThreeTriosGUI(model), model));
      } catch (IllegalArgumentException e) {
        throw new IllegalArgumentException("Invalid player type");
      }
      if (args.length > 1) {
        try  {
          player2Type = PlayerFactory.PlayerType.valueOf(args[1].toUpperCase());
          player2 = PlayerFactory.createPlayer(player2Type, PlayerColor.BLUE);
          player2Controller =
                  new ClassicThreeTriosController(player2, model,
                          new ClassicThreeTriosGUIWithHints(
                                  new ClassicThreeTriosGUI(model), model));
        } catch (IllegalArgumentException e) {
          throw new IllegalArgumentException("Invalid player type");
        }
      }
      try {
        model.startGame(player1Controller, player2Controller);
      } catch (IllegalArgumentException | IllegalStateException e) {
        System.out.println("Could not start game");
      }
    }
  }
}