package view;

import javax.swing.*;
import java.awt.*;
import model.GameCard;

public class CardPanel extends JPanel {
  private final GameCard card;
  private final Color ownerColor;
  private boolean selected = false;

  // Fixed font for consistency, regardless of size changes
  private static final Font CARD_FONT = new Font("Arial", Font.BOLD, 18);

  public CardPanel(GameCard card, Color ownerColor) {
    this.card = card;
    this.ownerColor = ownerColor;
  }

  public void setSelected(boolean selected) {
    this.selected = selected;
    repaint();
  }

  @Override
  protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    Graphics2D g2d = (Graphics2D) g;
    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

    // Background color for card
    g2d.setColor(ownerColor);
    g2d.fillRect(0, 0, getWidth(), getHeight());

    // Fixed font for card text
    g2d.setFont(CARD_FONT);
    g2d.setColor(Color.BLACK);

    // Positions for diamond layout, adjusted to panel dimensions for proportional stretching
    int centerX = getWidth() / 2;
    int centerY = getHeight() / 2;
    FontMetrics metrics = g2d.getFontMetrics(CARD_FONT);

    g2d.drawString(card.north.getAbbrev(), centerX - metrics.stringWidth(card.north.getAbbrev()) / 2, centerY - 20);
    g2d.drawString(card.south.getAbbrev(), centerX - metrics.stringWidth(card.south.getAbbrev()) / 2, centerY + 20);
    g2d.drawString(card.west.getAbbrev(), centerX - 30, centerY + metrics.getAscent() / 2);
    g2d.drawString(card.east.getAbbrev(), centerX + 20, centerY + metrics.getAscent() / 2);

    // Draw a black border
    g2d.setColor(Color.BLACK);
    g2d.setStroke(new BasicStroke(1));
    g2d.drawRect(0, 0, getWidth() - 1, getHeight() - 1);

    // Thicker border if selected
    if (selected) {
      g2d.setStroke(new BasicStroke(3));
      g2d.drawRect(2, 2, getWidth() - 4, getHeight() - 4);
    }
  }
}
