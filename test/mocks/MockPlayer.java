package mocks;

import model.PlayerColor;
import model.ThreeTriosModel;
import view.PlayerActions;

/**
 * A mock player for testing controller interactions.
 */
public class MockPlayer implements player.Player {
  private final PlayerColor color;
  private boolean notified;

  public MockPlayer(PlayerColor color) {
    this.color = color;
    this.notified = false;
  }

  @Override
  public PlayerColor getColor() {
    return color;
  }

  @Override
  public void play(ThreeTriosModel model) {
    this.notified = true; // Simulates the player being notified
  }

  @Override
  public void addFeaturesListener(PlayerActions features) {
    // Mock player does not use this in the test
  }

  public boolean wasNotified() {
    return notified;
  }

  public int getLastSelectedCard() {
    return 1;
  }
}
