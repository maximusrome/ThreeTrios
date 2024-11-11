package strategy;

import java.util.Scanner;

import model.ThreeTriosModel;

/**
 * A Strategy that asks the user where to play next.
 */
public class PromptUser implements RowColStrategy {
  Scanner input;

  /**
   * Constructs a new PromptUser that takes input from the console.
   */
  public PromptUser() {
    this(new Scanner(System.in));
  }

  /**
   * Constructs a new PromptUser that takes input from the given Scanner object.
   * @param input
   */
  public PromptUser(Scanner input) {
    this.input = input;
  }

  // TODO: Ensure that exceptions are caught if the input does not work and that
  //        continually seeks out input if input is invalid
  @Override
  public int[] chooseRowCol(ThreeTriosModel model) {
    int[] rowCol = new int[2];
    System.out.println("Enter a row and column:");
    int row = input.nextInt();
    int col = input.nextInt();
    rowCol[0] = row;
    rowCol[1] = col;
    return rowCol;
  }
}
