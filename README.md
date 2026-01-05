# SimulationApp

## Description
The essence of the project is a step-by-step simulation of a 2D world populated by creatures (herbivores and predators). 
In addition to creatures, the world contains resources (grass), which herbivores feed on, and static objects that cannot be interacted with—they simply occupy space.
The 2D world is represented as an N×M matrix, where each creature or object fully occupies a single cell. 
The presence of multiple objects or creatures within the same cell is not permitted.

Мир создается по заранее введенным настройкам.
Механика голода:
Каждое существо имеет здоровье которое уменьшается после каждого действия.
Если здоровье существа опускается до 0 существо погибает.

Механика декомпозиции:
Если в течении двух ходов ничего не происходит с существом оно превращается в траву.

Механика добавление существ:
Если существа определенного типа остается меньше двух то 3 существа такого же типа добавляются на карту.

Механика добавление травы:
Если травы на карте осталось меньше 2ух, на карту в рандомные места добавляется 4 куста



## Tech Stack
- Java 21
- JavaFX

## How to run
1. Clone repo
2. Run Main.java

## Status
In progress~~~~