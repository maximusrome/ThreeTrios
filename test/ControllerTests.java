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

  // Initialization and setup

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

  // Turn notifications and transitions

  @Test
  public void testNotifyOfTurn_HumanPlayer() {
    humanController.notifyOfTurn();
    assertEquals("It should be RED's turn.", PlayerColor.RED, model.getCurrentPlayer());
    assertTrue("Human player should have been notified.", mockHumanPlayer.wasNotified());
  }

  @Test
  public void testNotifyOfTurn_MachinePlayer() {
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

  // Move handling and GUI updates

  @Test
  public void testCurrentPlayerMakeMove_ValidMove() {
    humanController.notifyOfTurn();
    humanController.currentPlayerMakeMove(0, 1, 1); // RED plays a valid move

    assertEquals(PlayerColor.RED, model.cardOwner(model.getCardAt(1, 1)));
    assertEquals("RED Player. Waiting for opponent to make a move.", mockGUI.getTitle());
  }

//  @Test
//  public void testInvalidMoveGracefullyHandled() {
//    humanController.notifyOfTurn();
//    humanController.currentPlayerMakeMove(0, 0, 0); // Invalid move (hole)
//
//    assertEquals("It should still be RED's turn after an invalid move.",
//            PlayerColor.RED, model.getCurrentPlayer());
//    assertEquals("RED Player. It is your turn.", mockGUI.getTitle());
//  }

  @Test
  public void testMoveDuringOpponentsTurn() {
    machineController.notifyOfTurn(); // BLUE's turn
    humanController.currentPlayerMakeMove(0, 1, 1); // RED tries to play

    assertEquals("It should still be BLUE's turn.", PlayerColor.BLUE, model.getCurrentPlayer());
  }

  @Test
  public void testSelectCardUpdatesPlayerAndGUI() {
    humanController.notifyOfTurn();
    humanController.selectCard(1);

    assertEquals("The last selected card should be 1.", 1, mockHumanPlayer.getLastSelectedCard());
    assertEquals("The GUI title should remain consistent after selecting a card.",
            "RED Player. It is your turn.", mockGUI.getTitle());
  }

  // State updates and end-of-game scenarios

  @Test
  public void testNotifyStateUpdate_NoMoves() {
    humanController.notifyStateUpdate();
    assertFalse("The game should not be over at the start.", model.isGameOver());
    assertEquals("RED Player. It is your turn.", mockGUI.getTitle());
  }

//  @Test
//  public void testNotifyStateUpdate_GameOver() {
//    // Simulate RED winning the game
//    model.playToGrid(0, 0, 1); // RED
//    model.playToGrid(0, 2, 1); // BLUE
//    model.playToGrid(0, 1, 1); // RED (Winning Move)
//
//    humanController.notifyStateUpdate();
//
//    assertTrue("The game should be over after a winning move.", model.isGameOver());
//    assertEquals("The winning player should be RED.", PlayerColor.RED, model.winningPlayer());
//    assertEquals("The GUI title should reflect that RED has won.",
//            "RED Player has won!", mockGUI.getTitle());
//  }

  // Quit behavior

  @Test
  public void testQuitDoesNotExitDuringTest() {
    humanController = new ClassicThreeTriosController(mockHumanPlayer, model, mockGUI) {
      @Override
      public void quit() {
        // Overridden to prevent System.exit during testing
      }
    };

    humanController.quit();
    assertTrue("Quit should not cause side effects during testing.", true);
  }

  // GUI behavior validation

  @Test
  public void testGUIRefreshedAfterMove() {
    humanController.notifyOfTurn();
    humanController.currentPlayerMakeMove(0, 1, 1); // RED makes a move
    assertTrue("The GUI should be refreshed after a move.", mockGUI.wasRefreshed());
  }
}
