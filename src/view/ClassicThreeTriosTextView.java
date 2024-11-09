package view;

import java.awt.Color;
import java.io.IOException;

import model.PlayerColor;
import model.ThreeTriosModel;

/**
 * ClassicThreeTriosTextView represents the text-based view for the Three Trios game.
 * This view outputs the game state and messages to the console or a specified
 * Appendable object, showing the current player, game grid, and player hand.
 */
public class ClassicThreeTriosTextView implements ThreeTriosView {
  private final ThreeTriosModel model;
  private final Appendable out;

  /**
   * Creates a ClassicThreeTriosTextView where game states and messages
   * are represented in the given appendable.
   * @param model the model that is represented by the view
   * @param out the appendable to which text is appended
   * @throws IllegalArgumentException if the given appendable is null
   */
  public ClassicThreeTriosTextView(ThreeTriosModel model, Appendable out) {
    if (out == null) {
      throw new IllegalArgumentException("null appendable");
    }
    this.model = model;
    this.out = out;
  }

  /**
   * Renders the current game state of the model as text using toString. The rendering includes
   * the current player, the current state of the grid, and the hand of the current player.
   * It follows this format:
   * <ul>
   *    <li>The player is represented as - [Player: PLAYER_COLOR]</li>
   *    <li>A representation of the grid where each row is on a separate line,
   *          holes are represented by empty spaces, unoccupied occupiable cells
   *          with an underscore, and occupied occupiable cells with a letter
   *          representing the color of the player that owns the card in that space</li>
   *    <li>The hand is represented as - [Hand:] followed by [CARD_NAME NORTH SOUTH EAST WEST] -
   *          each on its own line with all of the cards currently in the player's hand</li>
   * </ul>
   */
  @Override
  public void render() throws IOException {
    try {
      out.append(toString());
    } catch (IOException e) {
      throw new IOException("Could not render");
    }
  }

  /**
   * Generates a string representation of the current game state,
   * including the current player, the game grid, and the player's hand.
   *
   * @return a string representation of the current game state
   */
  public String toString() {
    String gameState = "";
    // Display current player
    String playerColor;
    if (model.getCurrentPlayer() == PlayerColor.RED) {
      playerColor = "RED";
    } else {
      playerColor = "BLUE";
    }
    gameState += "Player: " + playerColor + "\n";
    // Display game grid
    for (int row = 0; row < model.getNumGridRows(); row++) {
      String rowRepresentation = "";
      for (int col = 0; col < model.getNumGridCols(); col++) {
        if (model.getCardAt(row, col) != null) {
          if (model.cardOwner(model.getCardAt(row, col)) == PlayerColor.RED) {
            rowRepresentation += "R";
          } else {
            rowRepresentation += "B";
          }
        } else if (model.isHole(row, col)) {
          rowRepresentation += " ";
        } else {
          rowRepresentation += "_";
        }
      }
      gameState += rowRepresentation + "\n";
    }
    // Display current player hand
    gameState += "Hand: \n";
    for (int idxInHand = 0; idxInHand < model.getPlayerHand(
            model.getCurrentPlayer()).size(); idxInHand++) {
      gameState += model.getPlayerHand(model.getCurrentPlayer()).get(idxInHand).toString() + "\n";
    }
    return gameState;
  }
}
