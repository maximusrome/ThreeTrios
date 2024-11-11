package controller.player;

import java.util.Scanner;

import model.PlayerColor;
import model.ThreeTriosModel;
import strategy.PromptUser;
import strategy.RowColStrategy;

/**
 * Represents a human player in the game of Three Trios.
 * The human player provides input to choose cards and make moves.
 */
public class HumanPlayer implements Player {
  private final PlayerColor color;
  private RowColStrategy strategy;

  /**
   * Constructs a HumanPlayer with the given color.
   * @param color the color of the player
   */
  public HumanPlayer(PlayerColor color) {
    this.color = color;
    this.strategy = new PromptUser();
  }

  @Override
  public int[] play(ThreeTriosModel model) {
    return strategy.chooseRowCol(model);
  }

  @Override
  public PlayerColor getPlayerColor() {
    return this.color;
  }
}
