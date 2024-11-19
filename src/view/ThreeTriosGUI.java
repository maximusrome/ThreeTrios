package view;

/**
 * Behaviors for rendering a GUI of a ThreeTrios model.
 */
public interface ThreeTriosGUI {

  /**
   * Makes this GUI visible when given true, hides it otherwise.
   * @param show whether the GUI should be visible or not
   */
  void display(boolean show);

  /**
   * Sets the features for this interface.
   * @param features the features
   */
  void setFeatureListeners(PlayerActions features);

  /**
   * Refreshes all components of the UI including the hands, title, and grid.
   */
  void refresh();

}
