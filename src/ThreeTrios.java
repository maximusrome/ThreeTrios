import java.io.File;
import java.util.ArrayList;
import java.util.List;

import controller.ClassicThreeTriosController;
import controller.ClassicThreeTriosControllerWithHints;
import controller.ThreeTriosController;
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
import view.ClassicThreeTriosGUIWithHints;
import view.ThreeTriosGUI;
import view.ThreeTriosGUIWithHints;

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
        playerArgs.add(arg);
      }
    }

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

    Player player1 = PlayerFactory.createPlayer(player1Type, PlayerColor.RED);
    Player player2 = PlayerFactory.createPlayer(player2Type, PlayerColor.BLUE);

    ThreeTriosGUIWithHints player1GUI = 
            new ClassicThreeTriosGUIWithHints(new ClassicThreeTriosGUI(model), model);
    ThreeTriosGUIWithHints player2GUI =
            new ClassicThreeTriosGUIWithHints(new ClassicThreeTriosGUI(model), model);

    ThreeTriosController player1Controller = new ClassicThreeTriosControllerWithHints(
            new ClassicThreeTriosController(player1, model, player1GUI), player1GUI);
    ThreeTriosController player2Controller = new ClassicThreeTriosControllerWithHints(
            new ClassicThreeTriosController(player2, model, player2GUI), player2GUI);
    try {
      model.startGame(player1Controller, player2Controller);
    } catch (IllegalArgumentException | IllegalStateException e) {
      System.out.println("Could not start game: " + e.getMessage());
    }
  }
}
