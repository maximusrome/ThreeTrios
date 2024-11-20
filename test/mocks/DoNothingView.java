package mocks;

import model.PlayerColor;
import view.PlayerActions;
import view.ThreeTriosGUI;

/**
 * A mock view that does not display anything.
 */
public class DoNothingView implements ThreeTriosGUI {
  @Override
  public void display(boolean show) {
    // do nothing!
  }

  @Override
  public void setFeatureListeners(PlayerActions features) {
    // do nothing!
  }

  @Override
  public void refresh() {
    // do nothing!
  }

  @Override
  public void selectCard(PlayerColor color, int cardIdxInHand) {
    // do nothing!
  }

  @Override
  public void setFrameTitle(String msg) {
    // do nothing!
  }
}
