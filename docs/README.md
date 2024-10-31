# Overview

Here lies the game of Three Trios! Three Trios is played by two players who take turns placing
cards on a regular grid. The placement of cards on the board initiates battles, where players can win
ownership of their opponent's cards. The goal of the game is to end with the most cards in
total, including both in hand and on board, when the grid has been entirely filled.

# Quick Start
In a main method:

ThreeTriosModel model = new ClassicThreeTriosModel();
<br>File gridConfig = new File("docs" + File.separator + "grid-three-by-three-holes-and-occupiable");
<br>File cardDatabase = new File("docs" + File.separator + "card-database-ten-cards");
<br>model.startGame(gridConfig, cardDatabase);

# Key Components

A ThreeTriosModel interface that contains several important features:
- The startGame method is used to begin the game and is passed two files, one for the grid configuration and another including cards
- The playToGrid method is used to play a specific card in the currentPlayers hand to a specific cell in the grid. This method manages battle functionality and will automatically switch turns to the other player after the battles have played out.
- A plethora of observations to peer into the current game state

A ThreeTriosView interface that contains one important feature:
- The render method is used to render the current game state

# Key Subcomponents

A ClassicThreeTriosModel class that implements the ThreeTriosModel interface and serves as the classic version of Three Trios. There are several classes/interfaces necessary for the model to work. The most important of these classes include ConfigReader, GameCard, GameGrid and Player.
- ConfigReader contains the behaviors necessary for reading the config files that are passed to the model
- GameCard represents the cards necessary for playing the game.
- GameGrid represents the game grid, including information on each cell including its type, and the card that occupies it if there is one.
- Player is an interface that represents Player behaviors. The model contains two human players that may eventually be swapped for computer players in the future if the user desires.

A ClassicThreeTriosTextView class that implements the ThreeTriosView interface. It's implementation of the render method produces a textual representation of the game that includes information regarding the current player, the current state of the grid, and the cards in the current player's hand.

# Looking to the Future - Human Players vs. AI

In considering the idea that AI players may be implemented we decided to create a player interface. There are several things to note about this interface and what we would like to do with it in the future:
- It includes behaviors that allow the model to set the player's hand, remove from their hand and look at the cards that they currently own which are on the grid.
- We plan to use the Strategy pattern to implement strategies regarding choosing a move for the player. A Human player will of course receive input from the user whereas an AI would use predefined strategies to make moves.

# Source Organization

There are three packages containing useful classes and interfaces
- model: Contains the model interface and ClassicThreeTriosModel class as well as any classes/interfaces that it uses to produce its behaviors. 
- view: Contains the view interface and the ClassicThreeTriosTextView for rendering the game textually.
- docs: Contains this document as well as several configuration files for the grid and cards.
