package view;

import javax.swing.*;
import java.awt.*;
import model.GameCard;

public class CardPanel extends JPanel {
  private final GameCard card;
  private final Color ownerColor;

  public CardPanel(GameCard card, Color ownerColor) {
    this.card = card;
    this.ownerColor = ownerColor;
    setPreferredSize(new Dimension(60, 60)); // Adjust as needed for grid size
  }

  // Ensures that each card maintains a square aspect ratio on resizing
  @Override
  public Dimension getPreferredSize() {
    int size = Math.min(getWidth(), getHeight());
    return new Dimension(size, size);
  }

  @Override
  protected void paintComponent(Graphics g) {
    super.paintComponent(g);

    Graphics2D g2d = (Graphics2D) g;
    g2d.setColor(ownerColor);
    g2d.fillRect(0, 0, getWidth(), getHeight()); // Draw card background

    g2d.setColor(Color.BLACK);
    g2d.setFont(new Font("Arial", Font.BOLD, 20));

    // Center coordinates for diamond layout
    int centerX = getWidth() / 2;
    int centerY = getHeight() / 2;

    // Draw values in diamond layout
    g2d.drawString(card.north.getAbbrev(), centerX, centerY - 15); // North
    g2d.drawString(card.south.getAbbrev(), centerX, centerY + 20); // South
    g2d.drawString(card.west.getAbbrev(), centerX - 20, centerY + 5); // West
    g2d.drawString(card.east.getAbbrev(), centerX + 20, centerY + 5); // East
  }
}
