import java.io.File;
import java.util.ArrayList;
import java.util.List;

import controller.ClassicThreeTriosController;
import model.ClassicThreeTriosModel;
import controller.ConfigReader;
import model.CompositeRule;
import model.FallenAceRule;
import model.PlayerColor;
import model.ReverseRule;
import model.RuleSet;
import model.VariantThreeTriosModel;
import player.Player;
import player.PlayerFactory;
import view.ClassicThreeTriosGUI;

/**
 * Main method for running a game of ThreeTrios.
 */
public class ThreeTrios {

  /**
   * Runs the game with a 5x5 grid layout including both occupiable cells and holes.
   *
   * @param args arguments for main
   */
  public static void main(String[] args) {
    File gridConfig5By5 = new File("docs" + File.separator + "grid-five-by-five");
    File cardDatabase18Cards = new File("docs" + File.separator + "card-database-eighteen-cards");

    ClassicThreeTriosModel model;

    // Parse command-line arguments for rules
    List<RuleSet> rules = new ArrayList<>();
    List<String> playerArgs = new ArrayList<>(); // Separate player arguments
    boolean reverseActive = false;


    for (String arg : args) {
      if (arg.equalsIgnoreCase("reverse")) {
        rules.add(new ReverseRule());
        reverseActive = true;
        System.out.println("Reverse rule enabled.");
      } else if (arg.equalsIgnoreCase("fallenAce")) {
        rules.add(new FallenAceRule(reverseActive));
        System.out.println("Fallen Ace rule enabled."+ reverseActive);
      } else {
        playerArgs.add(arg); // Treat all non-rule arguments as player arguments
      }
    }

    // Initialize the model based on the rules provided
    if (!rules.isEmpty()) {
      model = new VariantThreeTriosModel(
              ConfigReader.readGridConfig(gridConfig5By5),
              ConfigReader.readCardDatabase(cardDatabase18Cards),
              new CompositeRule(rules));
    } else {
      model = new ClassicThreeTriosModel(
              ConfigReader.readGridConfig(gridConfig5By5),
              ConfigReader.readCardDatabase(cardDatabase18Cards));
    }

    // Parse player types from playerArgs
    if (playerArgs.size() < 2) {
      throw new IllegalArgumentException("Two player types must be specified (e.g., 'human human').");
    }

    PlayerFactory.PlayerType player1Type;
    PlayerFactory.PlayerType player2Type;
    try {
      player1Type = PlayerFactory.PlayerType.valueOf(playerArgs.get(0).toUpperCase());
      player2Type = PlayerFactory.PlayerType.valueOf(playerArgs.get(1).toUpperCase());
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException("Invalid player type. Valid types are: human, ai, etc.");
    }

    // Create players and controllers
    Player player1 = PlayerFactory.createPlayer(player1Type, PlayerColor.RED);
    Player player2 = PlayerFactory.createPlayer(player2Type, PlayerColor.BLUE);

    ClassicThreeTriosController player1Controller = new ClassicThreeTriosController(
            player1, model, new ClassicThreeTriosGUI(model));
    ClassicThreeTriosController player2Controller = new ClassicThreeTriosController(
            player2, model, new ClassicThreeTriosGUI(model));

    // Start the game
    try {
      model.startGame(player1Controller, player2Controller);
    } catch (IllegalArgumentException | IllegalStateException e) {
      System.out.println("Could not start game: " + e.getMessage());
    }
  }
}
