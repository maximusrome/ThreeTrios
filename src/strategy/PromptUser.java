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
  public Posn choosePosn(ThreeTriosModel model) {
    System.out.println("Enter a row and column:");
    int row = input.nextInt();
    int col = input.nextInt();
    return new Posn(row, col);
  }
}
