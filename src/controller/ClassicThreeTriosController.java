package controller;

import model.ThreeTriosModel;
import view.ThreeTriosGUI;

public class ClassicThreeTriosController implements ThreeTriosController {
  private final ThreeTriosModel model;
  private final ThreeTriosGUI gui;

  public ClassicThreeTriosController(ThreeTriosModel model, ThreeTriosGUI gui) {
    this.model = model;
    this.gui = gui;
    this.gui.setFeatureListeners(this);
  }

  @Override
  public void playGame() {
    gui.display(true);
  }

  @Override
  public void currentPlayerMakeMove(int cardIdxInHand, int row, int col) {
    model.playToGrid(cardIdxInHand, row, col);
    gui.refresh();
  }

  @Override
  public void quit() {
    System.exit(0);
  }
}
