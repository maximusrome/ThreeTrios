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

        gui.playSelectedCardOnGrid(row, col); // Attempt to play card on the grid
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

        if (model.isHole(row, col)) {
          g.setColor(Color.LIGHT_GRAY);
        } else {
          g.setColor(new Color(213,199,0,255));
        }
        g.fillRect(x, y, cellWidth, cellHeight);

        g.setColor(Color.BLACK);
        g.drawRect(x, y, cellWidth, cellHeight);

        GameCard card = model.getCardAt(row, col);
        if (card != null) {
          Color ownerColor = model.cardOwner(card) == PlayerColor.RED ? new Color(255,170,173,255) : new Color(72,172,255,255);
          CardPanel cardPanel = new CardPanel(card, ownerColor);
          cardPanel.setBounds(x, y, cellWidth, cellHeight);

          cardPanel.paint(g.create(x, y, cellWidth, cellHeight));
        }
      }
    }
  }
}
