package view;

import java.io.IOException;

/**
 * Behaviors for rendering a GUI of a ThreeTrios model.
 */
public interface ThreeTriosGUI {

  /**
   * Renders a model as a graphical user interface.
   * @throws IOException if the rendering fails for some reason
   */
  void render() throws IOException;
}
