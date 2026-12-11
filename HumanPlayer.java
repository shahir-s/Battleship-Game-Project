package Projects.GameProject;

import java.util.Scanner;

public class HumanPlayer extends Player {
    private Scanner input;

    public HumanPlayer(Difficulty difficulty, Scanner input) {
        super(difficulty);
        this.input = input;
    }

    // Prompt until the player gives an unused, on-board coordinate
    @Override
    public Coordinate chooseAttack(Grid opponentGrid) {
        while (true) {
            System.out.print("Enter coordinate to attack (e.g. B3): ");
            Coordinate target = parseCoordinate(input.nextLine());
            if (target != null && opponentGrid.isAvailable(target)) {
                return target;
            }
            System.out.println("Invalid or already attacked. Try again.");
        }
    }

    // Helper: "B3" -> Coordinate(1, 2); returns null if the text is malformed
    private Coordinate parseCoordinate(String text) {
        text = text.trim().toUpperCase();
        if (text.length() < 2) return null;
        int row = text.charAt(0) - 'A';
        try {
            int column = Integer.parseInt(text.substring(1)) - 1;
            return new Coordinate(row, column);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
