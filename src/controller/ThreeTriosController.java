package controller;

import model.ModelFeatures;
import view.PlayerActions;

public interface ThreeTriosController extends PlayerActions, ModelFeatures {

  /**
   * Opens up the GUI for the player.
   */
  void startGUI();
}
