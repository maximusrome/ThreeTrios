package view;

import javax.swing.*;
import java.awt.*;
import model.PlayerColor;
import model.ReadOnlyThreeTriosModel;
import model.ThreeTriosModel;

public class ClassicThreeTriosGUI extends JFrame {
  private final ThreeTriosModel model;
  private final HandPanel player1Hand;
  private final HandPanel player2Hand;
  private final GridPanel gameGrid;

  private int selectedCardIndex = -1; // Track selected card index

  public ClassicThreeTriosGUI(ThreeTriosModel model) {
    this.model = model;

    // Create the components
    player1Hand = new HandPanel(new Color(255,170,173,255), this);
    player2Hand = new HandPanel(new Color(72,172,255,255), this);
    gameGrid = new GridPanel(model, this);

    // Set initial title to show current player
    updateTitle();

    setSize(1000, 800);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setupLayout();

    // Initialize hands and grid based on model
    updateUI();
  }

  private void setupLayout() {
    setLayout(new BorderLayout());

    // Add player hand panels
    add(player1Hand, BorderLayout.WEST);
    add(gameGrid, BorderLayout.CENTER);
    add(player2Hand, BorderLayout.EAST);
  }

  public void updateUI() {
    // Update player hands
    player1Hand.setHand(model.getPlayerHand(PlayerColor.RED));
    player2Hand.setHand(model.getPlayerHand(PlayerColor.BLUE));

    // Refresh game grid display
    gameGrid.updateGrid();

    // Update title to show current player
    updateTitle();

    revalidate();
    repaint();
  }

  // Method to update the frame title based on the current player
  private void updateTitle() {
    PlayerColor currentPlayerColor = model.getCurrentPlayer();
    String playerText = currentPlayerColor == PlayerColor.RED ? "RED" : "BLUE";
    setTitle("Current Player: " + playerText);
  }

  // Method to set the selected card index
  public void setSelectedCardIndex(int cardIndex) {
    this.selectedCardIndex = cardIndex;
  }

  // Method to play the card on the grid if a valid card is selected
  public void playSelectedCardOnGrid(int row, int col) {
    if (selectedCardIndex != -1) {
      if (model.isValidMove(selectedCardIndex, row, col)) {
        model.playToGrid(selectedCardIndex, row, col);
        selectedCardIndex = -1; // Reset selection after play
        updateUI();
      } else {
        System.out.println("Invalid move.");
      }
    }
  }
}
