import controller.ClassicThreeTriosController;
import controller.ConfigReader;
import model.ClassicThreeTriosModel;
import model.PlayerColor;
import model.ThreeTriosModel;
import org.junit.Before;
import org.junit.Test;
import mocks.DoNothingView;
import player.HumanPlayer;
import player.MachinePlayer;
import strategy.UpperMostLeftMost;
import view.ThreeTriosGUI;

import java.io.File;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;


/**
 * Tests for the ClassicThreeTriosController class.
 */
public class ControllerTests {
  private ThreeTriosModel model; // Model initialized with grid and card files
  private ThreeTriosGUI mockGUI; // Mock GUI using DoNothingView
  private ClassicThreeTriosController humanController;
  private ClassicThreeTriosController machineController;

  @Before
  public void setUp() {
    // Load grid and card files for the model
    File gridConfig = new File("docs" + File.separator
            + "grid-three-by-three-holes-and-occupiable");
    File cardDatabase = new File("docs" + File.separator
            + "card-database-seven-cards");

    // Initialize model with grid and cards
    model = new ClassicThreeTriosModel(
            ConfigReader.readGridConfig(gridConfig),
            ConfigReader.readCardDatabase(cardDatabase));

    // Set up the GUI and players
    mockGUI = new DoNothingView();
    HumanPlayer humanPlayer = new HumanPlayer(PlayerColor.RED);
    MachinePlayer machinePlayer = new MachinePlayer(new UpperMostLeftMost(), PlayerColor.BLUE);

    // Create controllers for human and machine players
    humanController = new ClassicThreeTriosController(humanPlayer, model, mockGUI);
    machineController = new ClassicThreeTriosController(machinePlayer, model, mockGUI);

    // Start the game
    model.startGame(humanController, machineController);
  }

  @Test
  public void testStartGUI_InitialTitle() {
    humanController.startGUI();
    assertEquals("RED Player. It is your turn.",
            ((DoNothingView) mockGUI).getTitle());
  }

  @Test
  public void testSetTitleUpdatesCorrectly() {
    humanController.notifyOfTurn();
    String expectedTitle = "RED Player. It is your turn.";
    assertEquals("The title should indicate RED's turn.", expectedTitle,
            ((DoNothingView) mockGUI).getTitle());

    machineController.notifyOfTurn();
    expectedTitle = "BLUE Player. Waiting for opponent to make a move.";
    assertEquals("The title should indicate BLUE's turn.", expectedTitle,
            ((DoNothingView) mockGUI).getTitle());
  }

  @Test
  public void testNotifyOfTurn_HumanPlayer_StateChanges() {
    humanController.notifyOfTurn();
    assertEquals("It should be RED's turn.", PlayerColor.RED, model.getCurrentPlayer());
  }

  @Test
  public void testNotifyOfTurn_MachinePlayer_AutomaticMove() {
    machineController.notifyOfTurn();
    assertEquals("It should switch back to RED's turn after BLUE plays.",
            PlayerColor.RED, model.getCurrentPlayer());
  }

  @Test
  public void testCurrentPlayerMakeMove_ValidMove() {
    humanController.notifyOfTurn();
    // RED plays a valid move
    humanController.currentPlayerMakeMove(0, 1, 1);
    assertEquals(PlayerColor.RED, model.cardOwner(model.getCardAt(1, 1)));
  }

  @Test
  public void testCurrentPlayerMakeMove_InvalidMove() {
    humanController.notifyOfTurn();
    // RED plays a valid move
    humanController.currentPlayerMakeMove(0, 0, 0);
    assertEquals("It should still be RED's turn after an invalid move.",
            PlayerColor.RED, model.getCurrentPlayer());
  }

  @Test
  public void testSelectCard_ValidSelection() {
    humanController.notifyOfTurn();
    humanController.selectCard(1);

    // Verify that the title updates to reflect the action
    String expectedTitle = "RED Player. It is your turn.";
    assertEquals("The title should correctly reflect RED's turn after selecting a card.",
            expectedTitle,
            ((DoNothingView) mockGUI).getTitle());
  }

  @Test
  public void testNotifyStateUpdate_GameInProgress() {
    humanController.notifyStateUpdate();
    assertFalse("The game should still be in progress.", model.isGameOver());
  }

  @Test
  public void testNotifyStateUpdate_GameOver_Winner() {
    // Simulate moves leading to RED winning
    humanController.notifyOfTurn();
    humanController.currentPlayerMakeMove(0, 1, 1); // RED
    machineController.notifyOfTurn();
    machineController.currentPlayerMakeMove(0, 0, 2); // BLUE
    humanController.notifyOfTurn();
    humanController.currentPlayerMakeMove(1, 1, 2); // RED
    machineController.notifyOfTurn();
    machineController.currentPlayerMakeMove(1, 0, 2); // BLUE
    humanController.notifyOfTurn();
    humanController.currentPlayerMakeMove(2, 1, 0); // RED wins

    humanController.notifyStateUpdate();
    assertTrue("The game should be over.", model.isGameOver());
    assertNotNull("There should be a winner.", model.winningPlayer());
    assertEquals("The winner should be RED.", PlayerColor.RED, model.winningPlayer());
  }

  @Test
  public void testNotifyStateUpdate_GameOver_Tie() {
    // Simulate a tied game
    humanController.notifyOfTurn();
    humanController.currentPlayerMakeMove(0, 0, 0); // RED
    machineController.notifyOfTurn();
    machineController.currentPlayerMakeMove(0, 1, 1); // BLUE
    humanController.notifyOfTurn();
    humanController.currentPlayerMakeMove(1, 2, 2); // RED
    machineController.notifyOfTurn();
    machineController.currentPlayerMakeMove(1, 0, 2); // BLUE
    humanController.notifyOfTurn();
    humanController.currentPlayerMakeMove(2, 1, 0); // RED
    machineController.notifyOfTurn();
    machineController.currentPlayerMakeMove(2, 2, 1); // BLUE

    humanController.notifyStateUpdate();
    assertTrue("The game should be over.", model.isGameOver());
    assertNull("The game should end in a tie.", model.winningPlayer());
  }

  @Test
  public void testQuitGame() {
    humanController.quit();
    assertTrue("No exceptions should be thrown when quitting the game.", true);
  }
}
