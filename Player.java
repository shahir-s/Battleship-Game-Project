package Projects.GameProject;

import java.util.Random;

public abstract class Player {
    protected Grid grid;
    protected Difficulty difficulty;
    protected Random random = new Random();

    public Player(Difficulty difficulty) {
        this.difficulty = difficulty;
        this.grid = new Grid(difficulty.getGridSize());
    }

    // For each ship type: try random spots/orientations until one fits
    public void placeShips() {
        for (ShipType type : difficulty.getShipTypes()) {
            Ship ship = new Ship(type);
            boolean placed = false;
            while (!placed) {
                Coordinate start = new Coordinate(random.nextInt(grid.getSize()),
                        random.nextInt(grid.getSize()));
                placed = grid.placeShip(ship, start, random.nextBoolean());
            }
        }
    }

    // Each kind of player decides on an attack in its own way
    public abstract Coordinate chooseAttack(Grid opponentGrid);

    // Returns true if the attack hit a ship
    public boolean receiveAttack(Coordinate coordinate) {
        return grid.recordAttack(coordinate);
    }

    // Hook for the AI to remember results. By default a player does nothing.
    public void notifyResult(Coordinate coordinate, boolean hit, Ship sunkShip) {
    }

    public boolean hasLost() {
        return grid.allShipsSunk();
    }

    public Grid getGrid() {
        return grid;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }
}
