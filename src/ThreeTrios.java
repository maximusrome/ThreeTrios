import java.io.File;

import model.ClassicThreeTriosModel;
import view.ClassicThreeTriosGUI;

public class ThreeTrios {
  public static void main(String[] args) {
    ClassicThreeTriosModel model = new ClassicThreeTriosModel();
    // Optionally start the game with a configuration

    File gridConfig5By5 = new File("docs" + File.separator +
            "grid-five-by-five");
    File cardDatabase18Cards = new File("docs" + File.separator +
            "card-database-eighteen-cards");

    File gird = new File("docs" + File.separator +
            "grid-three-by-three-holes-and-occupiable");
    File cardDatabase10Cards = new File("docs" + File.separator +
            "card-database-ten-cards");
    model.startGame(gridConfig5By5, cardDatabase18Cards);
    ClassicThreeTriosGUI gui = new ClassicThreeTriosGUI(model);
    gui.setVisible(true);
  }
}
