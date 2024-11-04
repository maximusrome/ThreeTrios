package view;

import java.io.IOException;

/**
 * Behaviors for rendering the state of a ThreeTrios model.
 */
public interface ThreeTriosView {

  /**
   * Renders a visual representation of the model (either as text, gui, etc.).
   * @throws IOException if the rendering fails for some reason
   */
  void render() throws IOException;
}
