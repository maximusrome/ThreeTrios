//
//import java.io.IOException;
//
//import javax.swing.*;
//
//public class ClassicThreeTriosGUI extends JFrame implements ThreeTriosView {
//  private HandPanel player1Hand;
//  private HandPanel player2Hand;
//  private GridPanel gameGrid;
//
//  @Override
//  public void render() throws IOException {
//    // TODO: complete this
//  }
//
//}
package view;

import javax.swing.*;
import java.awt.*;

import model.PlayerColor;
import model.ReadOnlyThreeTriosModel;

public class ClassicThreeTriosGUI extends JFrame {
  private final ReadOnlyThreeTriosModel model;
  private final HandPanel player1Hand;
  private final HandPanel player2Hand;
  private final GridPanel gameGrid;
  private final JLabel currentPlayerLabel;

  public ClassicThreeTriosGUI(ReadOnlyThreeTriosModel model) {
    this.model = model;

    // Create the components
    player1Hand = new HandPanel(Color.RED);
    player2Hand = new HandPanel(Color.BLUE);
    gameGrid = new GridPanel(model);
    currentPlayerLabel = new JLabel("Current player: RED", SwingConstants.CENTER);

    // Set up layout and add components
    setTitle("Three Trios Game");
    setSize(1000, 800);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setupLayout();

    // Initialize hands and grid based on model
    updateUI();
  }

  private void setupLayout() {
    setLayout(new BorderLayout());

    // Set up current player label at the top
    currentPlayerLabel.setFont(new Font("Arial", Font.BOLD, 16));
    add(currentPlayerLabel, BorderLayout.NORTH);

    // Add player hand panels
    add(player1Hand, BorderLayout.WEST);
    add(gameGrid, BorderLayout.CENTER);
    add(player2Hand, BorderLayout.EAST);
  }

  public void updateUI() {
    // Update the hands
    player1Hand.setHand(model.getPlayerHand(PlayerColor.RED));
    player2Hand.setHand(model.getPlayerHand(PlayerColor.BLUE));

    // Update the grid with current state
    gameGrid.updateGrid();

    // Update current player label
    PlayerColor currentPlayerColor = model.getCurrentPlayer();
    currentPlayerLabel.setText("Current Player: " + (currentPlayerColor == PlayerColor.RED ? "RED" : "BLUE"));
  }
}