package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import model.PlayerColor;
import model.ReadOnlyThreeTriosModel;
import model.GameCard;

public class GridPanel extends JPanel {
  private final ReadOnlyThreeTriosModel model;
  private int selectedRow = -1;
  private int selectedCol = -1;

  public GridPanel(ReadOnlyThreeTriosModel model) {
    this.model = model;
    setBackground(Color.GRAY);
    addMouseListener(new MouseAdapter() {
      @Override
      public void mouseClicked(MouseEvent e) {
        int cellWidth = getWidth() / model.getNumGridCols();
        int cellHeight = getHeight() / model.getNumGridRows();
        selectedRow = e.getY() / cellHeight;
        selectedCol = e.getX() / cellWidth;
        System.out.println("Selected cell: (" + selectedRow + ", " + selectedCol + ")");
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

        // Draw cell background
        if (model.isHole(row, col)) {
          g.setColor(Color.LIGHT_GRAY);  // Hole color
        } else {
          g.setColor(Color.YELLOW);
        }
        g.fillRect(x, y, cellWidth, cellHeight);

        // Draw cell border
        g.setColor(Color.BLACK);
        g.drawRect(x, y, cellWidth, cellHeight);

        // Draw card if there is one
        GameCard card = model.getCardAt(row, col);
        if (card != null) {
          Color ownerColor = model.cardOwner(card) == PlayerColor.RED ? Color.PINK : Color.CYAN;
          CardPanel cardPanel = new CardPanel(card, ownerColor);
          cardPanel.setBounds(x + 5, y + 5, cellWidth - 10, cellHeight - 10);

          // Add the card panel to GridPanel's graphics
          cardPanel.paint(g.create(x + 5, y + 5, cellWidth - 10, cellHeight - 10));
        }
      }
    }

    // Highlight selected cell
    if (selectedRow >= 0 && selectedCol >= 0) {
      g.setColor(Color.YELLOW);
      g.drawRect(selectedCol * cellWidth, selectedRow * cellHeight, cellWidth, cellHeight);
      g.drawRect(selectedCol * cellWidth + 1, selectedRow * cellHeight + 1, cellWidth - 2, cellHeight - 2);
    }
  }
}

