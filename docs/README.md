# Overview

Here lies the game of Three Trios! Three Trios is played by two players who take turns placing
cards on a regular grid. The placement of cards on the board initiates battles, where players can win
ownership of their opponent's cards. The goal of the game is to end with the most cards in
total, including both in hand and on board, when the grid has been entirely filled.

# Quick Start
Here is a main method to get you started:

public static void main(String[] args) {
File gridConfig5By5 = new File("docs" + File.separator +
"grid-five-by-five");
File cardDatabase18Cards = new File("docs" + File.separator +
"card-database-eighteen-cards");
ClassicThreeTriosModel model = new ClassicThreeTriosModel(
ConfigReader.readGridConfig(gridConfig5By5),
ConfigReader.readCardDatabase(cardDatabase18Cards));
ClassicThreeTriosGUI gui = new ClassicThreeTriosGUI(model);
gui.setVisible(true);
}

# Key Components

A ThreeTriosModel interface that contains several important features:
- The playToGrid method is used to play a specific card in the currentPlayers hand to a specific cell in the grid. This method manages battle functionality and will automatically switch turns to the other player after the battles have played out.
- A plethora of observations to peer into the current game state

A ThreeTriosView interface that contains one important feature:
- The render method is used to render the current game state

A ThreeTriosGUI interface that contains one import feature:
- The render method here is used to render the current game state graphically

# Key Subcomponents

A ClassicThreeTriosModel class that implements the ThreeTriosModel interface and serves as the classic version of Three Trios. There are several classes/interfaces necessary for the model to work. The most important of these classes include ConfigReader, GameCard, GameGrid and Player.
- GameCard represents the cards necessary for playing the game.
- GameGrid represents the game grid, including information on each cell including its type, and the card that occupies it if there is one.

A ClassicThreeTriosGUI class that implements the ThreeTriosGUI interface. It has several classes associated with it:
- CardPanel represents a card to be displayed
- GridPanel is a graphical representation of the game grid,
- HandPanel is a graphical representation of a player's hand

A GridMoveStrategy interface with several strategies that implement it:
- MostFlips
- PlayToCorner
- PromptUser
- UpperMostLeftMost_

A ClassicThreeTriosController class and interface soon to be implemented.
- The controller package currently houses the ConfigReader class that contains the behaviors necessary for reading the config files.

# Looking to the Future - Human Players vs. AI

In considering the idea that AI players may be implemented we decided to create a player interface. There are several things to note about this interface and what we would like to do with it in the future:
- It includes behaviors that allow the model to set the player's hand, remove from their hand and look at the cards that they currently own which are on the grid.
- We plan to use the Strategy pattern to implement strategies regarding choosing a move for the player. A Human player will of course receive input from the user whereas an AI would use predefined strategies to make moves.

# Source Organization

There are three important folders:
- src: Contains the model, view, player, and strategy packages each containing the interfaces and classes associated with that part.
- test: Contains all of our tests including tests for the interface, text view, implementation details of the ClassicThreeTriosModel class, and strategies. Also includes any mocks used in testing.
- docs: Contains this document, several configuration files for the grid and cards, and a transcript from the LogCellsInspectedModelMock that lists each cell that is inspected by the MostFlips strategy.

# Changes for Part 2

In part 2 of this assignment, we've made several changes to the model:
- Added an isValidMove observation to determine whether a certain move is valid
- Added the howManyFlips observation to determine how many cards the current player can flip with the given move
- Moved the ConfigReader class out of the model and into the controller
- Removed fields like playerHand, playerCardsOnGrid from the player class and created fields in the model to hold that information instead.
- The Player class was moved from the model to its own package outside the MVC