import java.io.File;

import controller.ClassicThreeTriosController;
import model.ClassicThreeTriosModel;
import controller.ConfigReader;
import model.CompositeRule;
import model.FallenAceRule;
import model.PlayerColor;
import player.HumanPlayer;
import player.Player;
import player.PlayerFactory;
import view.ClassicThreeTriosGUI;

import model.RuleSet;
import model.ReverseRule;
import model.VariantThreeTriosModel;

//
///**
// * Main method for running a game of ThreeTrios.
// */
//public class ThreeTrios {
//
//  /**
//   * Runs the game with a 5x5 grid layout including both occupiable cells and holes.
//   * @param args arguments for main
//   */
//  public static void main(String[] args) {
//    File gridConfig5By5 = new File("docs" + File.separator
//            + "grid-five-by-five");
//    File cardDatabase18Cards = new File("docs" + File.separator
//            + "card-database-eighteen-cards");
//    RuleSet ruleSet = null;
//    for (String arg : args) {
//      if (arg.equalsIgnoreCase("--reverse")) {
//        ruleSet = new ReverseRule();
//        System.out.println("Reverse rule enabled.");
//        break;
//      }
//    }
//
//    ClassicThreeTriosModel model;
//    if (ruleSet != null) {
//      model = new VariantThreeTriosModel(
//              ConfigReader.readGridConfig(gridConfig5By5),
//              ConfigReader.readCardDatabase(cardDatabase18Cards),
//              ruleSet);
//    } else {
//      model = new ClassicThreeTriosModel(
//              ConfigReader.readGridConfig(gridConfig5By5),
//              ConfigReader.readCardDatabase(cardDatabase18Cards));
//    }
//    ClassicThreeTriosController player1Controller;
//    ClassicThreeTriosController player2Controller =
//            new ClassicThreeTriosController(new HumanPlayer(PlayerColor.BLUE), model,
//                    new ClassicThreeTriosGUI(model));
//    Player player1;
//    Player player2;
//    PlayerFactory.PlayerType player1Type;
//    PlayerFactory.PlayerType player2Type;
//    if (args.length > 0) {
//      try  {
//        player1Type = PlayerFactory.PlayerType.valueOf(args[0].toUpperCase());
//        player1 = PlayerFactory.createPlayer(player1Type, PlayerColor.RED);
//        player1Controller =
//                new ClassicThreeTriosController(player1, model, new ClassicThreeTriosGUI(model));
//      } catch (IllegalArgumentException e) {
//        throw new IllegalArgumentException("Invalid player type");
//      }
//      if (args.length > 1) {
//        try  {
//          player2Type = PlayerFactory.PlayerType.valueOf(args[1].toUpperCase());
//          player2 = PlayerFactory.createPlayer(player2Type, PlayerColor.BLUE);
//          player2Controller =
//                  new ClassicThreeTriosController(player2, model, new ClassicThreeTriosGUI(model));
//        } catch (IllegalArgumentException e) {
//          throw new IllegalArgumentException("Invalid player type");
//        }
//      }
//      try {
//        model.startGame(player1Controller, player2Controller);
//      } catch (IllegalArgumentException | IllegalStateException e) {
//        System.out.println("Could not start game");
//      }
//    }
//  }
//}
import java.util.ArrayList;
import java.util.List;

public class ThreeTrios {

  public static void main(String[] args) {
    File gridConfig5By5 = new File("docs" + File.separator + "grid-five-by-five");
    File cardDatabase18Cards = new File("docs" + File.separator + "card-database-eighteen-cards");

    // Separate rule flags and player types
    List<String> flags = new ArrayList<>();
    List<String> playerArgs = new ArrayList<>();

    for (String arg : args) {
      if (arg.startsWith("--")) {
        flags.add(arg);
      } else {
        playerArgs.add(arg);
      }
    }

    // Determine the rule set
    RuleSet ruleSet = null;
    List<RuleSet> rules = new ArrayList<>();
    for (String flag : flags) {
      if (flag.equalsIgnoreCase("--reverse")) {
        rules.add(new ReverseRule());
        System.out.println("Reverse rule enabled.");
      } else if (flag.equalsIgnoreCase("--fallenAce")) {
        rules.add(new FallenAceRule());
        System.out.println("Fallen Ace rule enabled.");
      }
    }
    if (!rules.isEmpty()) {
      ruleSet = new CompositeRule(rules);
    }

    // Select the appropriate model
    ClassicThreeTriosModel model;
    if (ruleSet != null) {
      model = new VariantThreeTriosModel(
              ConfigReader.readGridConfig(gridConfig5By5),
              ConfigReader.readCardDatabase(cardDatabase18Cards),
              ruleSet
      );
      System.out.println("VariantThreeTriosModel created.");
    } else {
      model = new ClassicThreeTriosModel(
              ConfigReader.readGridConfig(gridConfig5By5),
              ConfigReader.readCardDatabase(cardDatabase18Cards)
      );
    }

    // Parse players
    if (playerArgs.size() < 2) {
      throw new IllegalArgumentException("You must specify two player types (e.g., 'human human').");
    }
    PlayerFactory.PlayerType player1Type;
    PlayerFactory.PlayerType player2Type;
    try {
      player1Type = PlayerFactory.PlayerType.valueOf(playerArgs.get(0).toUpperCase());
      player2Type = PlayerFactory.PlayerType.valueOf(playerArgs.get(1).toUpperCase());
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException("Invalid player type. Valid types: human, ai");
    }

    // Create players and controllers
    Player player1 = PlayerFactory.createPlayer(player1Type, PlayerColor.RED);
    Player player2 = PlayerFactory.createPlayer(player2Type, PlayerColor.BLUE);

    ClassicThreeTriosController player1Controller = new ClassicThreeTriosController(
            player1, model, new ClassicThreeTriosGUI(model));
    ClassicThreeTriosController player2Controller = new ClassicThreeTriosController(
            player2, model, new ClassicThreeTriosGUI(model));

    // Start the game
    model.startGame(player1Controller, player2Controller);
  }
}
