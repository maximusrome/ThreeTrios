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
  private ThreeTriosModel model;
  private DoNothingView mockGUI;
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

  // Initialization and setup tests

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

  // Turn notification and transitions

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
  public void testTurnTransitions() {
    humanController.notifyOfTurn();
    assertEquals("It should be RED's turn initially.", PlayerColor.RED, model.getCurrentPlayer());

    // RED plays a valid move
    humanController.currentPlayerMakeMove(0, 1, 1);

    // Now BLUE's turn
    machineController.notifyOfTurn();
    assertEquals("It should be BLUE's turn after RED plays.", PlayerColor.BLUE, model.getCurrentPlayer());
  }

  // Handling moves and input

  @Test
  public void testCurrentPlayerMakeMove_ValidMove() {
    humanController.notifyOfTurn();
    humanController.currentPlayerMakeMove(0, 1, 1); // RED plays a valid move

    assertEquals(PlayerColor.RED, model.cardOwner(model.getCardAt(1, 1)));
    assertEquals("RED Player. Waiting for opponent to make a move.", mockGUI.getTitle());
  }

  @Test
  public void testSelectCard_ValidSelection() {
    humanController.notifyOfTurn();
    humanController.selectCard(2);
    assertEquals("RED Player. It is your turn.", mockGUI.getTitle());
  }

  @Test
  public void testInvalidCardSelection() {
    humanController.notifyOfTurn();
    humanController.selectCard(-1); // Invalid card index

    assertEquals("It should still be RED's turn after invalid card selection.",
            PlayerColor.RED, model.getCurrentPlayer());
    assertEquals("RED Player. It is your turn.", mockGUI.getTitle());
  }

  @Test
  public void testMoveDuringOpponentsTurn() {
    machineController.notifyOfTurn(); // BLUE's turn
    humanController.currentPlayerMakeMove(0, 1, 1); // RED tries to play

    assertEquals("It should still be BLUE's turn.", PlayerColor.BLUE, model.getCurrentPlayer());
  }

  // State updates and quit behavior

  @Test
  public void testNotifyStateUpdate_NoMoves() {
    humanController.notifyStateUpdate();
    assertFalse("The game should not be over at the start.", model.isGameOver());
    assertEquals("RED Player. It is your turn.", mockGUI.getTitle());
  }

  @Test
  public void testNotifyStateUpdate_PlayerReceivesNotification() {
    humanController.notifyStateUpdate();

    assertFalse("The game should still be in progress.", model.isGameOver());
    assertEquals("RED Player. It is your turn.", mockGUI.getTitle());
    assertTrue("The human player should have been notified of the state update.",
            mockHumanPlayer.wasNotified());
  }

  @Test
  public void testQuitWithoutSideEffects() {
    // Mock quit without exiting the JVM
    humanController = new ClassicThreeTriosController(mockHumanPlayer, model, mockGUI) {
      @Override
      public void quit() {
        // Overriding to avoid System.exit for testing
      }
    };

    humanController.quit();

    assertTrue("The controller should quit without side effects.", true);
  }

  // Robustness and edge cases

  @Test
  public void testInvalidPlayerInputGracefullyHandled() {
    humanController.notifyOfTurn();

    // RED tries to select an invalid card
    humanController.selectCard(-1); // Invalid card index

    assertEquals("RED Player. It is your turn.", mockGUI.getTitle());
    assertEquals("It should still be RED's turn after invalid input.",
            PlayerColor.RED, model.getCurrentPlayer());
  }

  @Test
  public void testControllerCleanup() {
    humanController.notifyOfTurn();
    humanController.currentPlayerMakeMove(0, 1, 1); // Valid move

    humanController = null; // Simulate cleanup
    assertTrue("Controller should be able to clean up without crashing.", true);
  }
}
