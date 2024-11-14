# Overview

Here lies the game of Three Trios! Three Trios is played by two players who take turns placing
cards on a regular grid. The placement of cards on the board initiates battles, where players can win
ownership of their opponent's cards. The goal of the game is to end with the most cards in
total, including both in hand and on board, when the grid has been entirely filled.

# Quick Start
To start this game, ensure that all the project files here are contained within a singular folder. Then open a command-prompt/terminal and navigate to this folder. Type java -jar threetrios.jar and press ENTER. That's it!
If you'd prefer to run the game in an IDE, here is a main method to get you started:

public static void main(String[] args) {<br>
File gridConfig5By5 = new File("docs" + File.separator +<br>
"grid-five-by-five");<br>
File cardDatabase18Cards = new File("docs" + File.separator +<br>
"card-database-eighteen-cards");<br>
ClassicThreeTriosModel model = new ClassicThreeTriosModel(<br>
ConfigReader.readGridConfig(gridConfig5By5),<br>
ConfigReader.readCardDatabase(cardDatabase18Cards));<br>
ClassicThreeTriosGUI gui = new ClassicThreeTriosGUI(model);<br>
gui.setVisible(true);
}

# Key Components

A ThreeTriosModel interface that contains several important features:
- The playToGrid method is used to play a specific card in the currentPlayers hand to a specific cell in the grid. This method manages battle functionality and will automatically switch turns to the other player after the battles have played out.
- A plethora of observations to peer into the current game state.

A ThreeTriosView interface that contains one important feature:
- The render method is used to render the current game state.

A ThreeTriosGUI interface that contains one important feature:
- The render method here is used to render the current game state graphically.

A GridMoveStrategy interface that contains one important feature:
- The chooseMove method is used to pick a card index in the hand, row, and column for which to make a move. Each strategy that implements this interface decides the move returned by a different mechanism.

# Key Subcomponents

A ClassicThreeTriosModel class that implements the ThreeTriosModel interface and serves as the classic version of Three Trios. There are several classes/interfaces necessary for the model to work. The most important of these classes include ConfigReader, GameCard, GameGrid and Player.
- GameCard represents the cards necessary for playing the game.
- GameGrid represents the game grid, including information on each cell including its type, and the card that occupies it if there is one.

A ClassicThreeTriosGUI class that implements the ThreeTriosGUI interface. It has several classes associated with it:
- CardPanel represents a card to be displayed.
- GridPanel is a graphical representation of the game grid.
- HandPanel is a graphical representation of a player's hand.

Several strategies that implement the GridMoveStrategy interface:
- MostFlips - chooses a move based on which move will flip the most of the player's opponent's cards.
- PlayToCorner - chooses a move by inspecting each corner, and then which card would be hardest to flip in that corner.
- PromptUser - chooses a move by asking the user.
- UpperMostLeftMost - chooses the uppermost leftmost available position and the first card in the player's hand.

A ClassicThreeTriosController class and interface soon to be implemented.
- The controller package currently houses the ConfigReader class that contains the behaviors necessary for reading the config files.

# Source Organization

There are three important folders:
- src: Contains the model, view, player, and strategy packages each containing the interfaces and classes associated with that part.
- test: Contains all of our tests including tests for the interface, text view, implementation details of the ClassicThreeTriosModel class, and strategies. Also includes any mocks used in testing.
- docs: Contains this document, several configuration files for the grid and cards, and a transcript from the LogCellsInspectedModelMock that lists each cell that is inspected by the MostFlips strategy.

# Changes for Part 2

In part 2 of this assignment, we've made several changes to the model:
- Added an isValidMove observation to determine whether a given move is valid.
- Added the howManyFlips observation to determine how many cards the current player can flip with the given move.
- Moved the ConfigReader class out of the model and into the controller where it belongs.
- Moving the ConfigReader class meant that we also had to change the parameters of the ClassicThreeTriosModel constructor. It now takes a 2d array of CellTypes and a list of Strings as opposed to two files.
- Removed fields like playerHand, playerCardsOnGrid from the player class and created fields in the model to hold that information instead. 
- The Player class was moved from the model to its own package outside the MVC. We imagine using this player class in the future to implement computer vs human players.