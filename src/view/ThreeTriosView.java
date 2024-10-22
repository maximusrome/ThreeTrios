package view;

import java.io.IOException;

/**
 * Behaviors for rendering a view of the Three Trios game.
 */
public interface ThreeTriosView {

  /**
   * Renders a model in some manner (e.g. as text, or as graphics, etc.).
   * @throws IOException if the rendering fails for some reason
   */
  void render() throws IOException;
}
