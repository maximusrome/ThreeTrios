import java.io.File;

import controller.ClassicThreeTriosController;
import model.ClassicThreeTriosModel;
import controller.ConfigReader;
import view.ClassicThreeTriosGUI;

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
    ClassicThreeTriosGUI gui = new ClassicThreeTriosGUI(model);
    ClassicThreeTriosController controller = new ClassicThreeTriosController(model, gui);
    controller.playGame();
  }
}