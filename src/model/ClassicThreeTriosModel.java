package model;

import java.io.FileReader;
import java.util.List;

import player.Player;

/**
 * A classic version of the Three Trios game.
 */
public class ClassicThreeTriosModel implements ThreeTriosModel<GameCard> {
  private GameGrid grid;
  private List<GameCard> p1Hand;
  private List<GameCard> p2Hand;

  @Override
  public void startGame(FileReader config) {
    // stub
  }

  @Override
  public void playToGrid(int cardIdxInHand, int row, int col) {
    // stub
  }

  @Override
  public boolean isGameOver() {
    return false;
  }

  @Override
  public Player winningPlayer() {
    return null;
  }

  @Override
  public List<GameCard> getPlayerHand(Player player) {
    return null;
  }

  @Override
  public GameCard[][] getGameGrid() {
    return new GameCard[0][];
  }

}
