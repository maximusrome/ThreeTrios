package view;

import java.io.IOException;

import model.ThreeTriosModel;

public class ClassicThreeTriosTextView implements ThreeTriosView {
  private final ThreeTriosModel<?> model;
  private final Appendable out;

  /**
   * Creates a ClassicThreeTriosTextView where game states and messages are
   * displayed in the console.
   * @param model the model that is represented by the view
   */
  public ClassicThreeTriosTextView(ThreeTriosModel<?> model) {
    this.model = model;
    this.out = System.out;
  }

  /**
   * Creates a ClassicThreeTriosTextView where game states and messages
   * are represented in the given appendable.
   * @param model the model that is represented by the view
   * @param out the appendable to which text is appended
   * @throws IllegalArgumentException if the given appendable is null
   */
  public ClassicThreeTriosTextView(ThreeTriosModel<?> model, Appendable out) {
    if (out == null) {
      throw new IllegalArgumentException("null appendable");
    }
    this.model = model;
    this.out = out;
  }

  @Override
  public void render() throws IOException {
    // TODO: implement this
  }
}
