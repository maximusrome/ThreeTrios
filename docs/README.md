# Three Trios

Here lies the game of Three Trios! Three Trios is played by two players who take turns placing
cards on a regular grid. The placement of cards on the board initiates battles, where players can win
ownership of their opponent's cards



The game is played by two players who take turns placing cards on a regular grid.
* The placement of cards on the board initiates battles, where players can win over
* cards of the other player. The goal of the game is to end with the most cards in
* total, including both in hand and on board, when the grid has been entirely filled.

1. Implement the view DONE
2. Test the view/other model tests (including configreader exceptions)
3. ConfigReader should ensure that card names are unique (invariant-document this) DONE
4. Clean up rest of documentation DONE
5. Extra config files/card database (look at assignment)
6. Ensure that all exceptions specified in documentation are thrown DONE
7. Invariant documentation DONE
8. Style guide 
9. Read me

/**
* Returns an integer that represents a card index in the player's hand.
* The return value might be determined differently for human players (e.g., user input)
* and AI players (e.g., an algorithm).
* @return the index of the card to play from the hand
  */
  int chooseCardIndex();

/**
* Returns an integer array that includes a row and column representing a cell in the game grid.
* This return value might be determined differently for human players (e.g., user input)
* and AI players (e.g., an algorithm).
* @param grid the current state of the game grid
* @return an int array where the first element is the row and the second is the column
  */
  int[] chooseMove(GameGrid grid);

// Should catch scanner errors if there is not another int, also shouldn't throw exception,
// instead should keep checking for a new index
@Override
public int chooseCardIndex() {
System.out.println(color + ", choose a card to play (0-" + (hand.size() - 1) + "): ");
int cardIndex = scanner.nextInt();
if (cardIndex < 0 || cardIndex >= hand.size()) {
throw new IllegalArgumentException("Invalid card index.");
}
return cardIndex;
}

@Override
public int[] chooseMove(GameGrid grid) {
System.out.println(color + ", choose row and column to place the card: ");
int row = scanner.nextInt();
int col = scanner.nextInt();
if (row < 0 || col < 0 || row >= grid.getRowCount() || col >= grid.getColCount()) {
throw new IllegalArgumentException("Invalid row or column.");
}
return new int[]{row, col};
}
