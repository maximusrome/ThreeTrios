package view;

/**
 * A panel representing a Three Trios game grid.
 */
public interface ThreeTriosGridPanel {

  /**
   * Subscribes the given features as a listener to this panel.
   * @param features the listener
   */
  void setFeatureListeners(PlayerActions features);

  /**
   * Sets the currently selected index to the given card index or deselects
   * the card at the given index if it is already selected.
   * @param newCardIdx the new card index
   */
  public void setSelectedCardIdx(int newCardIdx);

  /**
   * Gets the currently selected card index which may be -1 if no card
   * is currently selected.
   */
  public int getSelectedCardIdx();

  /**
   * Refreshes the grid.
   */
  public void updateGrid();


}
