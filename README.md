# SimulationApp

## Description
The essence of the project is a step-by-step simulation of a 2D world populated by creatures (herbivores and predators). 
In addition to creatures, the world contains resources (grass), which herbivores feed on, and static objects that cannot be interacted with—they simply occupy space.
The 2D world is represented as an N×M matrix, where each creature or object fully occupies a single cell. 
The presence of multiple objects or creatures within the same cell is not permitted.

The world is created based on predefined settings entered in _src\ui\SimulationController.java.

A separate UI window for entering simulation settings is **planned**.

## Simulation Mechanics

**Hunger mechanic:**
- Each creature has health, which decreases after every action.
- If a creature’s health drops to 0, the creature dies.

**Decomposition mechanic:**
- If nothing happens to a creature for two turns, it turns into grass.

**Creature addition mechanic:**
- If fewer than two creatures of a specific type remain, three creatures of the same type are added to the map.

**Grass addition mechanic:**
- If fewer than two grass patches remain on the map, four grass bushes are added at random locations.


## Tech Stack
- Java 21
- JavaFX

## How to run
1. Clone repo
2. Configure simulation settings in src\ui\SimulationController.java -> initialize() method. 
3. Run Main.java

## Status
In progress