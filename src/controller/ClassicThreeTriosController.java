package controller;

import javax.swing.JOptionPane;

import model.PlayerColor;
import model.ThreeTriosModel;
import player.Player;
import view.ThreeTriosGUI;

/**
 * A controller representing one player in a classic game of three trios.
 */
public class ClassicThreeTriosController implements ThreeTriosController {
  private final ThreeTriosModel model;
  private final ThreeTriosGUI gui;
  Player player;
  private boolean inTurn;

  /**
   * Constructs a ClassicThreeTriosController that represents the given player.
   * @param player the player represented by this controller
   * @param model the model for the game that is being played
   * @param gui the gui to display the given model
   */
  public ClassicThreeTriosController(Player player, ThreeTriosModel model, ThreeTriosGUI gui) {
    this.inTurn = false;
    this.player = player;
    this.player.addFeaturesListener(this);
    this.model = model;
    this.gui = gui;
    this.gui.setFeatureListeners(this);
  }

  @Override
  public void startGUI() {
    gui.display(true);
    setTitle();
  }

  private void setTitle() {
    String titleText = "";
    titleText += player.getColor() + " Player. ";
    if (inTurn) {
      titleText += "It is your turn.";
    } else {
      titleText += "Waiting for opponent to make a move.";
    }
    gui.setFrameTitle(titleText);
  }

  @Override
  public void currentPlayerMakeMove(int cardIdxInHand, int row, int col) {
    System.out.println("currentPlayerMakeMove called for "
            + player.getColor() + ", inTurn: " + inTurn);
    if (inTurn) {
      try {
        inTurn = false;
        model.playToGrid(cardIdxInHand, row, col);
        gui.refresh();
        setTitle();
      } catch (IllegalStateException ise) {
        inTurn = true;
        JOptionPane.showMessageDialog(null,
                "Player " + player.getColor() + ": " + "Cannot play to grey cells, "
                        + "or cells that already have cards in them.");
      } catch (IllegalArgumentException iae) {
        inTurn = true;
        JOptionPane.showMessageDialog(null,
                "Player " + player.getColor() + ": "
                        + "Must select a card before placing on grid.");
      }
    }
  }

  @Override
  public void selectCard(int cardIdxInHand) {
    gui.selectCard(player.getColor(), cardIdxInHand);
    gui.refreshGrid(inTurn);
  }

  @Override
  public void quit() {
    System.exit(0);
  }

  @Override
  public void notifyOfTurn() {
    inTurn = true;
    setTitle();
    player.play(model);
  }

  @Override
  public void notifyStateUpdate() {
    gui.refresh();
    gui.selectCard(PlayerColor.BLUE, -1);
    gui.selectCard(PlayerColor.RED, -1);
    setTitle();
    if (model.isGameOver()) {
      if (model.winningPlayer() == null) {
        JOptionPane.showMessageDialog(null, ("It's a tie!"));
      } else {
        JOptionPane.showMessageDialog(null, (model.winningPlayer() + " has won!"));
      }
    }
  }

}
