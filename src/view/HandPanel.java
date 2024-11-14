package view;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import model.GameCard;

/**
 * A graphical representation of a player's hand in a game of ThreeTrios.
 */
public class HandPanel extends JPanel {
  private List<GameCard> hand;
  private int selectedCardIndex = -1;
  private final Color panelColor;

  /**
   * Constructs a HandPanel with the given color and gui to reference.
   * @param panelColor the color of the player's cards
   * @param gui the referenced gui
   */
  public HandPanel(Color panelColor, ClassicThreeTriosGUI gui) {
    this.panelColor = panelColor;
    setPreferredSize(new Dimension(150, 0));
    setBackground(panelColor);
    setLayout(new GridLayout(0, 1, 0, 0));

    addMouseListener(new MouseAdapter() {
      @Override
      public void mouseClicked(MouseEvent e) {
        if (hand == null || hand.isEmpty()) {
          return;
        }

        int cardHeight = getHeight() / hand.size();
        int clickedIndex = e.getY() / cardHeight;

        if (clickedIndex >= 0 && clickedIndex < hand.size()) {
          selectedCardIndex = (selectedCardIndex == clickedIndex) ? -1 : clickedIndex;
          System.out.println("Selected card at index: " + selectedCardIndex);
          gui.setSelectedCardIndex(selectedCardIndex); // Update selected card in GUI
          updateSelection();
        }
      }
    });
  }

  /**
   * Creates CardPanels to occupy this panel, each representing a card in the player's hand.
   * @param hand the player's hand to be represented
   */
  public void setHand(List<GameCard> hand) {
    this.hand = hand;
    selectedCardIndex = -1;
    removeAll();

    int cardHeight = getHeight() / Math.max(hand.size(), 1);
    for (int i = 0; i < hand.size(); i++) {
      GameCard card = hand.get(i);
      CardPanel cardPanel = new CardPanel(card, panelColor);
      cardPanel.setPreferredSize(new Dimension(getWidth(), cardHeight));
      cardPanel.setSelected(i == selectedCardIndex);
      add(cardPanel);
    }

    revalidate();
    repaint();
  }

  private void updateSelection() {
    for (int i = 0; i < getComponentCount(); i++) {
      CardPanel cardPanel = (CardPanel) getComponent(i);
      cardPanel.setSelected(i == selectedCardIndex);
    }
    repaint();
  }
}