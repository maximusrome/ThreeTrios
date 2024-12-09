package view;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JButton;
import javax.swing.JFrame;

import model.PlayerColor;
import model.ReadOnlyThreeTriosModel;

/**
 * A GUI for the game of ThreeTrios that offers the ability to display hints.
 */
public class ClassicThreeTriosGUIWithHints extends JFrame implements ThreeTriosGUIWithHints {
  private final ClassicThreeTriosGUI gui;
  private final GridPanelWithHints gameGrid;

  /**
   * Constructs a ThreeTrios gui with hints.
   * @param gui the gui to be decorated
   * @param model the model whose game state is to be displayed (should be the same model that
   *              was passed to the given gui when constructed)
   */
  public ClassicThreeTriosGUIWithHints(ClassicThreeTriosGUI gui, ReadOnlyThreeTriosModel model) {
    this.gui = gui;
    gameGrid = new GridPanelWithHints(gui.gameGrid, model);
    add(gameGrid, BorderLayout.CENTER);
    JButton hintButton = new JButton("Toggle hints");
    hintButton.setPreferredSize(new Dimension(hintButton.getPreferredSize().width, 30));
    hintButton.addActionListener(e -> revealHints());
    gui.add(hintButton, BorderLayout.SOUTH);
  }

  @Override
  public void display(boolean show) {
    gui.display(show);
  }

  @Override
  public void setFeatureListeners(PlayerActions features) {
    gui.setFeatureListeners(features);
    gameGrid.setFeatureListeners(features);
  }

  @Override
  public void refresh() {
    gui.refresh();
    gameGrid.updateGrid();
    revalidate();
    repaint();
  }

  @Override
  public void refreshGrid(boolean inTurn) {
    if (inTurn) {
      gameGrid.updateGrid();
    }
  }

  @Override
  public void selectCard(PlayerColor color, int cardIdxInHand) {
    gui.selectCard(color, cardIdxInHand);
  }

  @Override
  public void setFrameTitle(String msg) {
    gui.setFrameTitle(msg);
  }

  @Override
  public void revealHints() {
    gameGrid.revealHints();
  }
}
