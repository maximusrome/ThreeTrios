# Overview

Here lies the game of Three Trios! Three Trios is played by two players who take turns placing
cards on a regular grid. The placement of cards on the board initiates battles, where players can win
ownership of their opponent's cards. The goal of the game is to end with the most cards in
total, including both in hand and on board, when the grid has been entirely filled.

# Quick Start

To start this game, ensure that all the project files here are contained within a singular folder. Then open a command-prompt/terminal and navigate to this folder. Type java -jar threetrios.jar player1 player2, and replace player1 and player2 with the desired player type. Options include: human, mostflips, and corners. Once done, hit enter, and you're all set!

# Key Components

- A ThreeTriosModel interface that contains several important features:
  - A startGame method is used to set the player-action listeners (controllers) for the model and initiate the game
  - The playToGrid method is used to play a specific card in the currentPlayers hand to a specific cell in the grid. This method manages battle functionality and will automatically switch turns to the other player after the battles have played out.
  - The ability to emit model-events to notify players when the game state has been update.
  - A plethora of observations to peer into the current game state.
    <br>

- A ThreeTriosGUI interface that contains several important features:
  - The ability to make itself visible with the display method.
  - The refresh method, used for updating the UI in accordance with any changes made to the current game state.
  - The ability to make a card in the hand appear as selected with the selectCard method.
  - The setFrameTitle method, used to update the text of the window's title.
  - The ability to emit player-action events if a player interacts with the GUI.
    <br>

- A GridMoveStrategy interface that contains one important feature:
  - The chooseMove method is used to pick a card index in the hand, row, and column for which to make a move. Each strategy that implements this interface decides the move returned by a different mechanism.
    <br>

- A Player interface that contains several important features:
  - The play method, used to select a move and make that move on a model.
  - The ability to emit player-action events if a machine player decides to make a move.
    <br>
  
- A ThreeTriosController interface that contains several important features:
  - The ability to update its associated view.
  - The ability to listen to player-action events and model-events and react accordingly.

# Key Subcomponents

- A ClassicThreeTriosModel class that implements the ThreeTriosModel interface and serves as the classic version of Three Trios. There are several classes/interfaces necessary for the model to work. The most important of these classes include ConfigReader, GameCard, GameGrid and Player.
  - GameCard represents the cards necessary for playing the game.
  - GameGrid represents the game grid, including information on each cell including its type, and the card that occupies it if there is one.
    <br>
  
- A ClassicThreeTriosGUI class that implements the ThreeTriosGUI interface. It has several classes associated with it:
  - CardPanel represents a card to be displayed.
  - GridPanel is a graphical representation of the game grid.
  - HandPanel is a graphical representation of a player's hand.
    <br>
  
- A HumanPlayer and MachinePlayer class that implement the Player interface.
  - The HumanPlayer class represents a human player, and thus it does not emit any player-action events as the view is responsible for that in this case.
  - The MachinePlayer class represents a machine player that makes moves utilizing a given strategy. This player will emit player-action events after deciding which move to make.
    <br>
  
- Several strategies that implement the GridMoveStrategy interface:
  - MostFlips - chooses a move based on which move will flip the most of the player's opponent's cards.
  - PlayToCorner - chooses a move by inspecting each corner, and then which card would be hardest to flip in that corner. Defaults to the UpperMostLeftMost strategy if unable to play to a corner.
  - UpperMostLeftMost - chooses the uppermost leftmost available position and the first card in the player's hand.
    <br>
  
- A ClassicThreeTriosController class that implements the ThreeTriosController interface.
  - Listens to player-action events and model events, and reacts accordingly.
    <br>
  
- A ConfigReader class used to translate config files into data that is understood by the model.
  <br>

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

# Changes for Part 3

In part 3 of this assignment we've made several changes to the program:
- Created a features interface called PlayerActions so that the view now emits player-action events, and the controller can listen for them.
- Added a startGame method to the model that essentially acts as a setFeatureListener method for the two players.
- Accordingly, added a ModelFeatures detailing model-events that may be emitted by the model. We then configured the model to notify players when it is their turn, and when an updated has been made to the current game state.

# Changes for Extra Credit

For the extra credit we were able to implement Level 0 and Level 1:
- For level 0, we created several new decorators to decorate the gui and its components up to the controller class. We used these decorated components in the main method to utilize the new hints feature.
- For level 1, we created several classes to accomodate new rules and did not have to change any prior code, rather we just used our new VariantRuleModel in the main method to use our rules and altered the main method to look for new command line args.