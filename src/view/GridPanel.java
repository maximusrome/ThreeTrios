package view;

import javax.swing.JPanel;
import javax.swing.border.LineBorder;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import model.GameCard;
import model.PlayerColor;
import model.ReadOnlyThreeTriosModel;

/**
 * Graphical representation of the grid in a game of ThreeTrios.
 */
public class GridPanel extends JPanel {
  private final ReadOnlyThreeTriosModel model;

  /**
   * Produces a GridPanel with the given model.
   * @param model the model that will be represented by the GridPanel
   */
  public GridPanel(ReadOnlyThreeTriosModel model) {
    this.model = model;
    setLayout(new GridLayout(model.getNumGridRows(), model.getNumGridCols()));
    setBackground(Color.LIGHT_GRAY);

    addMouseListener(new MouseAdapter() {
      @Override
      public void mouseClicked(MouseEvent e) {
        int cellWidth = getWidth() / model.getNumGridCols();
        int cellHeight = getHeight() / model.getNumGridRows();
        int row = e.getY() / cellHeight;
        int col = e.getX() / cellWidth;
        System.out.println("Selected cell: (" + row + ", " + col + ")");
        repaint();
      }
    });

    // Initialize the grid
    updateGrid();
  }

  /**
   * Refreshes the grid.
   */
  public void updateGrid() {
    removeAll(); // Clear any existing components to refresh the grid

    int rows = model.getNumGridRows();
    int cols = model.getNumGridCols();
    LineBorder cellBorder = new LineBorder(Color.BLACK, 1); // Black border around each cell

    for (int row = 0; row < rows; row++) {
      for (int col = 0; col < cols; col++) {
        GameCard card = model.getCardAt(row, col);

        JPanel cell;
        if (model.isHole(row, col)) {
          // Empty cell for holes
          cell = new JPanel();
          cell.setBackground(Color.LIGHT_GRAY);
        } else {
          if (card != null) {
            // Create a CardPanel for the card, matching styling with the hand
            Color ownerColor = model.cardOwner(card)
                    == PlayerColor.RED ? new Color(255, 170, 173) : new Color(72, 172, 255);
            cell = new CardPanel(card, ownerColor); // Use CardPanel for occupied cells
          } else {
            // Empty occupiable cell with grid background color
            cell = new JPanel();
            cell.setBackground(new Color(213, 199, 0));
          }
        }

        // Apply border to each cell
        cell.setBorder(cellBorder);
        add(cell); // Add the cell to the grid
      }
    }

    revalidate();
    repaint();
  }
}