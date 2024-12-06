package view;

public interface ThreeTriosGridPanel {

  void setFeatureListeners(PlayerActions features);

  public void setSelectedCardIdx(int newCardIdx);

  public int getSelectedCardIdx();

  public void updateGrid();


}
