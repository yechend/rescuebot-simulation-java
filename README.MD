# RescueBot: Disaster Response Simulation Engine (Java)

A modular Java-based simulation system that models ethical decision-making in rescue scenarios, designed with a layered architecture and clear separation of concerns.

---

## 📐 System Architecture

<p align="center">
  <img src="docs/architecture.png" width="700"/>
</p>

📄 Full architecture diagram: [View PDF](docs/architecture.pdf)

### Key Design Highlights
- Layered architecture: `core → simulation → model → exception`
- Encapsulation of domain entities (Character, Location, Scenario)
- Separation of responsibilities:
  - Decision logic → `core`
  - Data models → `model`
  - Execution & logging → `simulation`
- Extensible design for adding new scenario types or rules

---

## 📁 Project Structure

```text
src/main/java/rescuebot/
│
├── core/            # Core decision engine and orchestration logic
│   ├── RescueBot.java        # Main entry point and decision workflow controller
│   └── RescueSorting.java    # Implements sorting/prioritisation logic for rescue decisions
│
├── model/           # Domain entities representing the simulation state
│   ├── Character.java       # Base class defining shared attributes and behaviours
│   ├── Human.java           # Human-specific attributes and validation logic
│   ├── Animal.java          # Animal-specific attributes and characteristics
│   ├── Location.java        # Represents a rescue location and associated characters
│   ├── Scenario.java        # Encapsulates a full rescue scenario with multiple locations
│   └── Coordinates.java     # Stores spatial data for locations
│
├── simulation/      # Simulation execution, logging, and analytics
│   ├── RescueSimulation.java   # Runs simulation loops and scenario processing
│   ├── RescueStatistics.java   # Tracks survival outcomes and decision metrics
│   ├── LogStatistics.java      # Handles logging and audit data generation
│   ├── RescueAudit.java        # Records decisions for traceability and review
│   └── Statistics.java         # Shared interface/abstraction for statistics modules
│
└── exception/       # Custom exception handling for robust input validation
    ├── InvalidInputException.java           # Handles invalid user or system input
    ├── InvalidDataFormatException.java      # Handles malformed data scenarios
    └── InvalidCharacteristicException.java  # Handles invalid character attributes
```
---

## 🧠 Core Functionality

### Ethical Decision Engine
- Evaluates scenarios involving multiple characters and locations
- Applies rule-based logic to determine optimal rescue decisions

### Scenario Simulation
- Loads scenarios from input files
- Runs simulation loops with configurable behaviour
- Produces audit logs and statistics

### Domain Modelling
- Character hierarchy: `Human` and `Animal` extend `Character`
- Location-based grouping
- Scenario-driven decision inputs

### Statistics & Auditing
- Tracks survival rates, decisions, and outcomes
- Outputs structured logs for analysis

---

## ⚙️ Tech Stack

- Java  
- Object-Oriented Design (OOD)  
- Modular architecture  

---

## 🚀 How to Run

```bash
# Compile
javac -d out $(find src/main/java -name "*.java")

# Run
java -cp out rescuebot.core.RescueBot
```

## 📄 License

This project is licensed under the MIT License.  
