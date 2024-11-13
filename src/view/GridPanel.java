package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import model.GameCard;
import model.PlayerColor;
import model.ReadOnlyThreeTriosModel;

public class GridPanel extends JPanel {
  private final ReadOnlyThreeTriosModel model;
  private final ClassicThreeTriosGUI gui;

  public GridPanel(ReadOnlyThreeTriosModel model, ClassicThreeTriosGUI gui) {
    this.model = model;
    this.gui = gui;
    setBackground(Color.LIGHT_GRAY);
    addMouseListener(new MouseAdapter() {
      @Override
      public void mouseClicked(MouseEvent e) {
        int cellWidth = getWidth() / model.getNumGridCols();
        int cellHeight = getHeight() / model.getNumGridRows();
        int row = e.getY() / cellHeight;
        int col = e.getX() / cellWidth;
        System.out.println("Selected cell: (" + row + ", " + col + ")");
        gui.playSelectedCardOnGrid(row, col);
        repaint();
      }
    });
  }

  public void updateGrid() {
    repaint();
  }

  @Override
  protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    int rows = model.getNumGridRows();
    int cols = model.getNumGridCols();
    int cellWidth = getWidth() / cols;
    int cellHeight = getHeight() / rows;

    for (int row = 0; row < rows; row++) {
      for (int col = 0; col < cols; col++) {
        int x = col * cellWidth;
        int y = row * cellHeight;

        // Draw the background and grid cell borders
        g.setColor(model.isHole(row, col) ? Color.LIGHT_GRAY : new Color(213, 199, 0, 255));
        g.fillRect(x, y, cellWidth, cellHeight);
        g.setColor(Color.BLACK);
        g.drawRect(x, y, cellWidth, cellHeight);

        GameCard card = model.getCardAt(row, col);
        if (card != null) {
          // Simplify card rendering directly within GridPanel
          g.setColor(model.cardOwner(card) == PlayerColor.RED ? new Color(255,170,173,255) : new Color(72,172,255,255));
          g.fillRect(x, y, cellWidth, cellHeight);

          g.setColor(Color.BLACK);
          g.drawString(card.north.getAbbrev(), x + cellWidth / 2, y + cellHeight / 4); // Example position adjustments
          g.drawString(card.south.getAbbrev(), x + cellWidth / 2, y + 3 * cellHeight / 4);
          g.drawString(card.west.getAbbrev(), x + cellWidth / 4, y + cellHeight / 2);
          g.drawString(card.east.getAbbrev(), x + 3 * cellWidth / 4, y + cellHeight / 2);
        }
      }
    }
  }
}
