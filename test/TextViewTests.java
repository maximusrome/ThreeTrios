import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.io.File;
import java.io.IOException;
import java.util.Random;

import model.ClassicThreeTriosModel;
import controller.ConfigReader;
import model.ThreeTriosModel;
import utils.ModelStarter;
import view.ClassicThreeTriosTextView;
import view.ThreeTriosView;

/**
 * Tests for behaviors of the ThreeTriosTextView class.
 */
public class TextViewTests {

  ThreeTriosModel gameStarted3By3;
  ThreeTriosModel gameStarted5By5;
  ThreeTriosView view3By3;
  ThreeTriosView view5By5;
  StringBuilder out3By3;
  StringBuilder out5By5;
  File gridConfig3By3;
  File cardDatabase7Cards;
  File gridConfig5By5;
  File cardDatabase18Cards;

  @Before
  public void init() {
    gridConfig3By3 = new File("docs" + File.separator +
            "grid-three-by-three-holes-and-occupiable");
    cardDatabase7Cards = new File("docs" + File.separator +
            "card-database-seven-cards");
    gameStarted3By3 = new ClassicThreeTriosModel(
            ConfigReader.readGridConfig(gridConfig3By3),
            ConfigReader.readCardDatabase(cardDatabase7Cards),
            new Random(1));
    ModelStarter.startModel(gameStarted3By3);
    gridConfig5By5 = new File("docs" + File.separator +
            "grid-five-by-five");
    cardDatabase18Cards = new File("docs" + File.separator +
            "card-database-eighteen-cards");
    gameStarted5By5 = new ClassicThreeTriosModel(
            ConfigReader.readGridConfig(gridConfig5By5),
            ConfigReader.readCardDatabase(cardDatabase18Cards),
            new Random(1));
    ModelStarter.startModel(gameStarted5By5);
    out3By3 = new StringBuilder();
    out5By5 = new StringBuilder();
    view3By3 = new ClassicThreeTriosTextView(gameStarted3By3, out3By3);
    view5By5 = new ClassicThreeTriosTextView(gameStarted5By5, out5By5);
  }

  @Test
  public void renderViewStartGame() {
    tryRender(view3By3);
    Assert.assertEquals(out3By3.toString(),
            "Player: RED\n"
                    + " _ \n"
                    + " _ \n"
                    + " _ \n"
                    + "Hand: \n"
                    + "HeroKnight A 2 4 4\n"
                    + "CorruptKing 7 3 9 A\n");
  }

  @Test
  public void renderViewMidGame() {
    gameStarted3By3.playToGrid(0, 0, 1);
    gameStarted3By3.playToGrid( 0, 1, 1);
    tryRender(view5By5);
    Assert.assertEquals(out5By5.toString(),
            "Player: RED\n"
                    + "__ __\n"
                    + "__ __\n"
                    + "  _  \n"
                    + "__ __\n"
                    + "__ __\n"
                    + "Hand: \n"
                    + "CrazyOwl A 9 A 2\n"
                    + "CoolWave 2 3 9 A\n"
                    + "SkyDragon 3 9 2 A\n"
                    + "WorldDragon 8 3 5 7\n"
                    + "LovelyGrass A 9 3 2\n"
                    + "HappyPumpkin 4 3 3 7\n"
                    + "SkyWhale 4 5 9 9\n"
                    + "CorruptKing 7 3 9 A\n"
                    + "AngryDragon 2 8 9 9\n");
  }

  @Test
  public void renderViewEndGame() {
    gameStarted3By3.playToGrid(0, 0, 1);
    gameStarted3By3.playToGrid( 0, 1, 1);
    gameStarted3By3.playToGrid(0, 2, 1);
    tryRender(view3By3);
    Assert.assertEquals(out3By3.toString(),
            "Player: RED\n"
                    + " R \n"
                    + " R \n"
                    + " R \n"
                    + "Hand: \n");
  }

  private void tryRender(ThreeTriosView view) {
    try {
      view.render();
    } catch (IOException e) {
      // do nothing - just for testing
    }
  }

}
