import java.io.File;

import model.ClassicThreeTriosModel;
import controller.ConfigReader;
import view.ClassicThreeTriosGUI;

/**
 * Main method for running a game of ThreeTrios.
 */
public class ThreeTrios {
  public static void main(String[] args) {
    File gridConfig5By5 = new File("docs" + File.separator
            + "grid-five-by-five");
    File cardDatabase18Cards = new File("docs" + File.separator
            + "card-database-eighteen-cards");
    ClassicThreeTriosModel model = new ClassicThreeTriosModel(
            ConfigReader.readGridConfig(gridConfig5By5),
            ConfigReader.readCardDatabase(cardDatabase18Cards));
    ClassicThreeTriosGUI gui = new ClassicThreeTriosGUI(model);
    gui.setVisible(true);
  }
}