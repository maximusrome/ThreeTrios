import controller.ClassicThreeTriosController;
import controller.ConfigReader;
import model.ClassicThreeTriosModel;
import model.PlayerColor;
import model.ThreeTriosModel;
import mocks.DoNothingView;
import mocks.MockPlayer;
import org.junit.Before;
import org.junit.Test;

import java.io.File;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Tests for the ClassicThreeTriosController class.
 */
public class ControllerTests {
  private ThreeTriosModel model; // Model initialized with grid and card files
  private DoNothingView mockGUI; // Mock GUI using DoNothingView
  private MockPlayer mockHumanPlayer;
  private MockPlayer mockMachinePlayer;
  private ClassicThreeTriosController humanController;
  private ClassicThreeTriosController machineController;

  @Before
  public void setUp() {
    // Load grid and card files for the model
    File gridConfig = new File("docs" + File.separator + "grid-three-by-three-holes-and-occupiable");
    File cardDatabase = new File("docs" + File.separator + "card-database-seven-cards");

    // Initialize model with grid and cards
    model = new ClassicThreeTriosModel(
            ConfigReader.readGridConfig(gridConfig),
            ConfigReader.readCardDatabase(cardDatabase));

    // Set up mock GUI and mock players
    mockGUI = new DoNothingView();
    mockHumanPlayer = new MockPlayer(PlayerColor.RED);
    mockMachinePlayer = new MockPlayer(PlayerColor.BLUE);

    // Create controllers
    humanController = new ClassicThreeTriosController(mockHumanPlayer, model, mockGUI);
    machineController = new ClassicThreeTriosController(mockMachinePlayer, model, mockGUI);

    // Start the game
    model.startGame(humanController, machineController);
  }

  @Test
  public void testStartGUI_InitialTitle() {
    humanController.startGUI();
    assertEquals("RED Player. It is your turn.", mockGUI.getTitle());
  }

  @Test
  public void testSetTitleUpdatesCorrectly() {
    humanController.notifyOfTurn();
    assertEquals("RED Player. It is your turn.", mockGUI.getTitle());

    machineController.notifyOfTurn();
    assertEquals("BLUE Player. It is your turn.", mockGUI.getTitle());
  }

  @Test
  public void testNotifyOfTurn_HumanPlayer_StateChanges() {
    humanController.notifyOfTurn();
    assertEquals("It should be RED's turn.", PlayerColor.RED, model.getCurrentPlayer());
    assertTrue("Human player should have been notified.", mockHumanPlayer.wasNotified());
  }

  @Test
  public void testNotifyOfTurn_MachinePlayer_AutomaticMove() {
    machineController.notifyOfTurn();
    assertEquals("It should switch back to RED's turn after BLUE plays.",
            PlayerColor.RED, model.getCurrentPlayer());
    assertTrue("Machine player should have been notified.", mockMachinePlayer.wasNotified());
  }

  @Test
  public void testCurrentPlayerMakeMove_ValidMove() {
    humanController.notifyOfTurn();
    // RED plays a valid move
    humanController.currentPlayerMakeMove(0, 1, 1);
    assertEquals(PlayerColor.RED, model.cardOwner(model.getCardAt(1, 1)));
    assertEquals("RED Player. Waiting for opponent to make a move.", mockGUI.getTitle());
  }

  @Test
  public void testNotifyStateUpdate_GameInProgress() {
    humanController.notifyStateUpdate();
    assertFalse("The game should still be in progress.", model.isGameOver());
    assertEquals("RED Player. It is your turn.", mockGUI.getTitle());
  }
}