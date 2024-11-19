package controller;

import model.ThreeTriosModel;
import player.Player;
import view.ThreeTriosGUI;

public class ClassicThreeTriosController implements ThreeTriosController {
  private final ThreeTriosModel model;
  private final ThreeTriosGUI gui;
  Player player;
  private boolean inTurn;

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
  }

  @Override
  public void currentPlayerMakeMove(int cardIdxInHand, int row, int col) {
    System.out.println("currentPlayerMakeMove called for " + player.getColor() + ", inTurn: " + inTurn);
    if (inTurn) {
      try {
        inTurn = false;
        model.playToGrid(cardIdxInHand, row, col);
        gui.refresh();
      } catch (IllegalStateException | IllegalArgumentException e) {
        inTurn = true;
      }
    }
  }

  @Override
  public void quit() {
    System.exit(0);
  }

  @Override
  public void notifyOfTurn() {
    System.out.println("notifyOfTurn called for " + player.getColor() + ", inTurn: " + inTurn);
    inTurn = true;
    player.play(model);
  }

  @Override
  public void notifyStateUpdate() {
    gui.refresh();
  }

}
