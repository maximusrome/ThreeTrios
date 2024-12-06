package controller;

import view.PlayerActionsWithHints;
import view.ThreeTriosGUIWithHints;

public class ClassicThreeTriosControllerWithHints implements
        ThreeTriosController, PlayerActionsWithHints {
  private final ThreeTriosController controller;
  private final ThreeTriosGUIWithHints gui;

  public ClassicThreeTriosControllerWithHints(ThreeTriosController controller,
                                              ThreeTriosGUIWithHints gui) {
    this.controller = controller;
    this.gui = gui;
  }

  @Override
  public void startGUI() {
    controller.startGUI();
  }

  @Override
  public void notifyOfTurn() {
    controller.notifyOfTurn();
  }

  @Override
  public void notifyStateUpdate() {
    controller.notifyStateUpdate();
  }

  @Override
  public void currentPlayerMakeMove(int cardIdxInHand, int row, int col) {
    controller.currentPlayerMakeMove(cardIdxInHand, row, col);
  }

  @Override
  public void selectCard(int cardIdxInHand) {
    controller.selectCard(cardIdxInHand);
  }

  @Override
  public void quit() {
    controller.quit();
  }

  @Override
  public void toggleHints() {
    gui.revealHints();
  }
}
