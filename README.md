# ThreeTrios Card Game

A sophisticated card game implementation demonstrating object-oriented design principles, design patterns, and software architecture. Built as part of CS3500 Object-Oriented Design course.

## Game Overview

ThreeTrios is a strategic card game where two players take turns placing cards on a 5x5 grid. Players battle for card ownership through strategic placement, with the goal of ending with the most cards when the grid is filled.

## Features

- **Interactive GUI** with real-time game state visualization
- **Multiple AI Strategies** (MostFlips, PlayToCorner, UpperMostLeftMost)
- **Human vs AI / Human vs Human** gameplay
- **Game Variants** with configurable rules (Reverse, Fallen Ace)
- **Hint System** for enhanced user experience
- **Extensible Architecture** for easy feature additions

## Architecture & Design Patterns

### MVC (Model-View-Controller) Pattern
- **Model**: `ClassicThreeTriosModel` - Core game logic and state management
- **View**: `ClassicThreeTriosGUI` - User interface components
- **Controller**: `ClassicThreeTriosController` - Event handling and coordination

### Strategy Pattern
- `GridMoveStrategy` interface with multiple implementations:
  - `MostFlipsStrategy` - Maximizes opponent card flips
  - `PlayToCornerStrategy` - Strategic corner placement
  - `UpperMostLeftMostStrategy` - Simple positional strategy

### Factory Pattern
- `PlayerFactory` - Creates different player types (Human, AI)
- `ConfigReader` - Parses game configuration files

### Observer Pattern
- Event-driven communication between Model, View, and Controller
- Real-time GUI updates based on game state changes

### Composite Pattern
- `CompositeRule` - Combines multiple game rules for variants
- `VariantThreeTriosModel` - Extends base model with additional rules

## Getting Started

### Prerequisites
- Java 8 or higher
- Git

### Installation & Running
```bash
# Clone the repository
git clone <your-repo-url>
cd threetrios

# Compile the project
javac -cp src src/ThreeTrios.java

# Run the game
java -cp src ThreeTrios human mostflips
```

### Player Types
- `human` - Human player with GUI interface
- `mostflips` - AI using MostFlips strategy (maximizes opponent card flips)
- `corners` - AI using PlayToCorner strategy (strategic corner placement)

### Game Variants
- `reverse` - Reverse rule variant
- `fallenAce` - Fallen Ace rule variant

Example: `java -cp src ThreeTrios human mostflips reverse`

## Project Structure

```
src/
├── model/          # Game logic and state management
├── view/           # GUI components and user interface
├── controller/     # Event handling and game coordination
├── player/         # Player implementations (Human, AI)
├── strategy/       # AI strategy implementations
└── ThreeTrios.java # Main entry point

test/               # Comprehensive unit tests
docs/               # Configuration files and documentation
images/             # Screenshots and visual assets
```

## Testing

The project includes comprehensive unit tests covering:
- Model interface and implementation
- Controller logic
- Strategy algorithms
- GUI components
- Game rule variants

Run tests with your preferred testing framework (JUnit).

## Key Design Decisions

### Separation of Concerns
- Clear boundaries between Model, View, and Controller
- Each component has a single responsibility
- Easy to modify one layer without affecting others

### Extensibility
- Strategy pattern allows easy addition of new AI algorithms
- Composite rule system supports multiple game variants
- Factory pattern enables new player types

### Maintainability
- Well-documented interfaces
- Comprehensive test coverage
- Configuration-driven game setup

### User Experience
- Intuitive GUI with visual feedback
- Hint system for new players
- Real-time game state updates

## Screenshots

![Start of Game](images/StartOfGame.png)
*Game initialization with empty 5x5 grid*

![Mid Game](images/MidGame.png)
*Active gameplay with cards placed and battles in progress*

![Player Selection](images/RedSelected.png)
*Player card selection interface*

## Future Enhancements

- **Network Multiplayer** - Online play capabilities
- **Advanced AI** - Machine learning-based strategies
- **Tournament Mode** - Multiple game sessions
- **Custom Card Sets** - User-defined card configurations
- **Statistics Tracking** - Game performance analytics

## Technologies Used

- **Java** - Primary programming language
- **Java Swing** - GUI framework
- **JUnit** - Testing framework
- **Design Patterns** - MVC, Strategy, Factory, Observer, Composite

## Learning Outcomes

This project demonstrates:
- **Object-Oriented Design** principles and best practices
- **Software Architecture** patterns and their implementation
- **Event-Driven Programming** with observer pattern
- **GUI Development** with Java Swing
- **Testing Strategies** for complex applications
- **Code Organization** and maintainability

## Contributing

This is an academic project, but suggestions and feedback are welcome!

## License

This project is part of CS3500 Object-Oriented Design coursework.

---

**Built for learning Object-Oriented Design principles**
