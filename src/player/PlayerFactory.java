package player;

import model.PlayerColor;
import strategy.MostFlips;
import strategy.PlayToCorner;

/**
 * A player factory class for creating players by type.
 */
public class PlayerFactory {

  /**
   * Represents a player.
   */
  public enum PlayerType {
    HUMAN("human"),
    MOSTFLIPS("mostflips"),
    CORNERS("corners");

    public final String strat;

    PlayerType(String strat) {
      this.strat = strat;
    }
  }

  /**
   * Creates an instance of a Player depending on the given player type.
   * @param type the type of player to be created
   * @param color the color of the player to be created
   * @return the appropriate player object
   */
  public static Player createPlayer(PlayerType type, PlayerColor color) {
    switch (type) {
      case HUMAN:
        return new HumanPlayer(color);
      case MOSTFLIPS:
        return new MachinePlayer(new MostFlips(), color);
      case CORNERS:
        return new  MachinePlayer(new PlayToCorner(), color);
      default:
        throw new IllegalArgumentException("Invalid player type");
    }
  }

}
