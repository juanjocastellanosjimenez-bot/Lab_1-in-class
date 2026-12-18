package Application;

import java.security.SecureRandom;

public class DiceGame {

    private static final SecureRandom random = new SecureRandom();

    // Rolls four dice, prints each one and returns the total
    private static int rollFourDice() {
        int sum = 0;

        for (int i = 1; i <= 4; i++) {
            int die = random.nextInt(6) + 1;
            System.out.println("Dice " + i + ": " + die);
            sum += die;
        }

        System.out.println("Total: " + sum);
        return sum;
    }

    public static void main(String[] args) {

        // First roll
        int firstRoll = rollFourDice();

        switch (firstRoll) {
            case 7: case 11: case 15: case 21:
                System.out.println("You win!");
                break;

            case 10: case 12: case 13: case 19:
            case 20: case 22: case 23: case 24:
                System.out.println("You lose!");
                break;

            default:
                System.out.println("Your goal number is: " + firstRoll);
                System.out.println("Roll the four dice again.");
                System.out.println();
                System.out.println("Second Roll:");

                int secondRoll = rollFourDice();

                if (secondRoll == firstRoll) {
                    System.out.println("You rolled the goal number. You win!");
                } else {
                    System.out.println("You did not roll the goal number. You lose!");
                }
        }
    }
}