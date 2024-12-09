package view;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.JPanel;
import javax.swing.JTextField;

import model.ReadOnlyThreeTriosModel;

/**
 * Represents a grid panel that offers the ability to display hints.
 */
public class GridPanelWithHints extends AGridPanel {
  private final AGridPanel panel;
  private final ReadOnlyThreeTriosModel model;
  private boolean showHints;

  /**
   * Constructs a grid panel with hints.
   * @param panel the panel to be decorated
   * @param model the model whose game state is to be displayed
   */
  public GridPanelWithHints(AGridPanel panel, ReadOnlyThreeTriosModel model) {
    this.panel = panel;
    this.model = model;
    this.showHints = false;
    this.addKeyListener(new HintKeyListener());
  }

  @Override
  public void setFeatureListeners(PlayerActions features) {
    panel.setFeatureListeners(features);
  }

  @Override
  public void setSelectedCardIdx(int newCardIdx) {
    panel.setSelectedCardIdx(newCardIdx);
  }

  @Override
  public int getSelectedCardIdx() {
    return panel.getSelectedCardIdx();
  }

  @Override
  public void updateGrid() {
    panel.updateGrid();
    int count = 0;
    for (Component comp : panel.getComponents()) {
      if (comp.getBackground().equals(new Color(213, 199, 0)) && showHints) {
        String numFlips;
        if (panel.getSelectedCardIdx() != -1) {
          int row = (count - (count % model.getNumGridRows())) / model.getNumGridRows();
          int col = count % model.getNumGridCols();
          numFlips = "" + model.howManyFlips(panel.getSelectedCardIdx(), row, col);
        } else {
          numFlips = "0";
        }
        JTextField textField = new JTextField(numFlips);
        textField.setBackground(comp.getBackground());
        textField.setBorder(null);
        textField.setFont(new Font("Arial", Font.PLAIN, 18));
        ((JPanel) comp).add(textField);
      }
      count++;
    }
  }

  public void revealHints() {
    showHints = !showHints;
    updateGrid();
  }

  private class HintKeyListener extends KeyAdapter {
    @Override
    public void keyPressed(KeyEvent e) {
      System.out.println("key pressed: " + e);
      if (e.getKeyCode() == KeyEvent.VK_H) {
        revealHints();
      }
    }
  }
}
