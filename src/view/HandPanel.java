package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import model.GameCard;

public class HandPanel extends JPanel {
  private List<GameCard> hand;
  private int selectedCardIndex = -1;
  private final Color panelColor;

  public HandPanel(Color panelColor) {
    this.panelColor = panelColor;
    setPreferredSize(new Dimension(150, 0));
    setBackground(panelColor);
    setLayout(new GridLayout(0, 1));  // No vertical gap between cards

    addMouseListener(new MouseAdapter() {
      @Override
      public void mouseClicked(MouseEvent e) {
        if (hand == null || hand.isEmpty()) return;

        int cardHeight = getHeight() / hand.size();
        int clickedIndex = e.getY() / cardHeight;

        // Toggle selection or deselect if clicking outside
        if (clickedIndex >= 0 && clickedIndex < hand.size()) {
          selectedCardIndex = (selectedCardIndex == clickedIndex) ? -1 : clickedIndex;
          System.out.println("Selected card at index: " + selectedCardIndex);
        } else {
          selectedCardIndex = -1;
        }
        repaint();
      }
    });

  }

  public void setHand(List<GameCard> hand) {
    this.hand = hand;
    selectedCardIndex = -1;  // Reset any previously selected card
    removeAll(); // Clear previous card components

    for (GameCard card : hand) {
      CardPanel cardPanel = new CardPanel(card, panelColor);
      add(cardPanel);
    }

    revalidate();
    repaint();
  }

  @Override
  protected void paintComponent(Graphics g) {
    super.paintComponent(g);

    if (hand != null) {
      int cardHeight = getHeight() / hand.size();

      for (int i = 0; i < hand.size(); i++) {
        int yPosition = i * cardHeight;
        GameCard card = hand.get(i);

        // Draw each card with a border, just like in GridPanel
        g.setColor(Color.LIGHT_GRAY);
        g.fillRect(0, yPosition, getWidth(), cardHeight); // Draw card background

        g.setColor(Color.BLACK);
        g.drawRect(0, yPosition, getWidth() - 1, cardHeight - 1); // Draw black border

        // If the card is selected, add a yellow highlight
        if (i == selectedCardIndex) {
          g.setColor(new Color(255, 255, 0, 100)); // Semi-transparent yellow
          g.fillRect(0, yPosition, getWidth(), cardHeight);
        }

        // Draw the card values in diamond layout within the card area
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 12));
        int centerX = getWidth() / 2;
        int centerY = yPosition + cardHeight / 2;

        g.drawString(card.north.getAbbrev(), centerX, centerY - 15); // North
        g.drawString(card.south.getAbbrev(), centerX, centerY + 20); // South
        g.drawString(card.west.getAbbrev(), centerX - 20, centerY + 5); // West
        g.drawString(card.east.getAbbrev(), centerX + 20, centerY + 5); // East
      }
    }
  }
}
