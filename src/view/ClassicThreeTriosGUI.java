package view;

import javax.swing.JFrame;
import javax.swing.JPanel;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;

import model.PlayerColor;
import model.ReadOnlyThreeTriosModel;

/**
 * Represents a Graphical user interface for a classic game of ThreeTrios.
 */
public class ClassicThreeTriosGUI extends JFrame {
  private final ReadOnlyThreeTriosModel model;
  private final HandPanel player1Hand;
  private final HandPanel player2Hand;
  private final GridPanel gameGrid;

  /**
   * Constructs a GUI with the given ThreeTrios model.
   * @param model the model represnted by the GUI
   */
  public ClassicThreeTriosGUI(ReadOnlyThreeTriosModel model) {
    this.model = model;

    // Create the components
    player1Hand = new HandPanel(new Color(255, 170, 173, 255), this);
    player2Hand = new HandPanel(new Color(72, 172, 255, 255), this);
    gameGrid = new GridPanel(model);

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

    // Create white spacer panels
    JPanel leftSpacer = new JPanel();
    leftSpacer.setBackground(Color.WHITE);
    leftSpacer.setPreferredSize(new Dimension(15, 0)); // Width of 15 pixels for the left spacer

    JPanel rightSpacer = new JPanel();
    rightSpacer.setBackground(Color.WHITE);
    rightSpacer.setPreferredSize(new Dimension(15, 0)); // Width of 15 pixels for the right spacer

    // Add the components to the frame with spacers between hand panels and grid
    JPanel westPanel = new JPanel(new BorderLayout());
    westPanel.add(player1Hand, BorderLayout.WEST);
    westPanel.add(leftSpacer, BorderLayout.EAST);

    JPanel eastPanel = new JPanel(new BorderLayout());
    eastPanel.add(rightSpacer, BorderLayout.WEST);
    eastPanel.add(player2Hand, BorderLayout.EAST);

    add(westPanel, BorderLayout.WEST);
    add(gameGrid, BorderLayout.CENTER);
    add(eastPanel, BorderLayout.EAST);
  }

  /**
   * Refreshes the UI.
   */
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

  /**
   * Updates the frame title based on the current player.
   */
  private void updateTitle() {
    PlayerColor currentPlayerColor = model.getCurrentPlayer();
    String playerText = currentPlayerColor == PlayerColor.RED ? "RED" : "BLUE";
    setTitle("Current Player: " + playerText);
  }

  /**
   * Sets the selected card index.
   * @param cardIndex the index in hand of the selected card
   */
  public void setSelectedCardIndex(int cardIndex) {
    // Track selected card index
  }
}