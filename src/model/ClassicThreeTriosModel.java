package model;

import java.io.FileReader;
import java.util.List;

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

}
