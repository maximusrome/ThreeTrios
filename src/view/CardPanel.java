package view;

import javax.swing.*;
import java.awt.*;
import model.GameCard;

public class CardPanel extends JPanel {
  private final GameCard card;
  private final Color ownerColor;
  private boolean selected = false; // Flag to indicate if this card is selected

  public CardPanel(GameCard card, Color ownerColor) {
    this.card = card;
    this.ownerColor = ownerColor;
    setPreferredSize(new Dimension(40, 90)); // Adjust as needed for grid size
  }

  // Method to set selection state and repaint the card
  public void setSelected(boolean selected) {
    this.selected = selected;
    repaint();
  }

  @Override
  protected void paintComponent(Graphics g) {
    super.paintComponent(g);

    Graphics2D g2d = (Graphics2D) g;
    g2d.setColor(ownerColor);
    g2d.fillRect(0, 0, getWidth(), getHeight()); // Draw card background

    g2d.setColor(Color.BLACK);
    g2d.setFont(new Font("Arial", Font.BOLD, 18));

    // Center coordinates for diamond layout
    int centerX = getWidth() / 2;
    int centerY = getHeight() / 2;

    // Draw values in diamond layout
    g2d.drawString(card.north.getAbbrev(), centerX, centerY - 15); // North
    g2d.drawString(card.south.getAbbrev(), centerX, centerY + 20); // South
    g2d.drawString(card.west.getAbbrev(), centerX - 20, centerY + 5); // West
    g2d.drawString(card.east.getAbbrev(), centerX + 20, centerY + 5); // East

    // Draw a black border around the card, similar to grid cell borders
    g2d.setColor(Color.BLACK);
    g2d.setStroke(new BasicStroke(1)); // Thin black border
    g2d.drawLine(0, getHeight() - 1, getWidth(), getHeight() - 1); // Bottom line


    // If selected, draw a thicker black border inside the card border
    if (selected) {
      g2d.setColor(Color.BLACK);
      g2d.setStroke(new BasicStroke(3)); // Thicker black border
      g2d.drawRect(1, 1, getWidth() - 3, getHeight() - 3); // Draw inner black border
    }
  }
}
