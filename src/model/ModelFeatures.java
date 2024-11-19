package model;

/**
 * Represents a features interface for the ClassicThreeTriosModel.
 */
public interface ModelFeatures {

  /**
   * Notifies a player that it is their turn.
   */
  void notifyOfTurn();

  /**
   * Notifies a player that a move has been made on the board.
   * Refreshes the view accordingly
   */
  void notifyStateUpdate();
}
