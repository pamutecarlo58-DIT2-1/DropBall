
import java.util.Scanner;
import java.util.Random;

public class DropBall {

    static Scanner sc = new Scanner(System.in);
    static Random random = new Random();

    static String playerName;
    static int credits = 500;

    // Display game title
    public static void displayTitle() {
        System.out.println("\n==================================");
        System.out.println("           DROP BALL");
        System.out.println("==================================");
    }

    // Display game board
    public static void displayBoard() {

        System.out.println("\n           DROP");
        System.out.println("             O");
        System.out.println("            / \\");
        System.out.println("         O   O   O");
        System.out.println("          \\ / \\ /");
        System.out.println("           O   O");
        System.out.println("          / \\ / \\");
        System.out.println("         O   O   O");
        System.out.println("          \\ / \\ /");
        System.out.println("           O   O");
        System.out.println("==================================");
        System.out.println("       | 1 | 2 | 3 | 4 | 5 |");
        System.out.println("==================================");
    }

    // Ball animation
    public static int dropBall(int chosenNumber) {

        int position = 2;

        System.out.println("\nDropping the ball...\n");

        for (int i = 0; i < 7; i++) {

            position += random.nextInt(3) - 1;

            if (position < 0) {
                position = 0;
            }

            if (position > 4) {
                position = 4;
            }

            System.out.println("           O");

            try {
                Thread.sleep(400);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return 0;
            }
        }

        // Generate final random slot
        int result = random.nextInt(5) + 1;

        return result;
    }

    // Main game
    public static void main(String[] args) {

        displayTitle();

        System.out.print("Enter Player Name: ");
        playerName = sc.nextLine();

        System.out.println("\nWelcome, " + playerName + "!");
        System.out.println("Starting Credits: " + credits);

        boolean playing = true;

        while (playing) {

            displayTitle();
            displayBoard();

            System.out.println("\nPlayer: " + playerName);
            System.out.println("Available Credits: " + credits);

            if (credits < 20) {
                System.out.println("\nInsufficient credits!");
                System.out.println("Game Over!");
                break;
            }

            System.out.println("\n[1] Play Game");
            System.out.println("[2] Exit");

            System.out.print("\nEnter Choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input!");
                sc.next();
                continue;
            }

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    // Choose number
                    System.out.print("\nChoose a number (1-5): ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid number!");
                        sc.next();
                        break;
                    }

                    int chosenNumber = sc.nextInt();

                    if (chosenNumber < 1 || chosenNumber > 5) {
                        System.out.println("Choose only from 1 to 5!");
                        break;
                    }

                    // Enter bet
                    System.out.print("Enter Bet Amount: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid bet!");
                        sc.next();
                        break;
                    }

                    int bet = sc.nextInt();

                    if (bet < 20 || bet % 20 != 0) {
                        System.out.println(
                            "Bet must be 20, 40, 60, 80, and so on."
                        );
                        break;
                    }

                    if (bet > credits) {
                        System.out.println("Not enough credits!");
                        break;
                    }

                    System.out.println("\nYour Chosen Number: " + chosenNumber);
                    System.out.println("Your Bet: " + bet);

                    // Deduct bet
                    credits -= bet;

                    // Drop ball
                    int result = dropBall(chosenNumber);

                    System.out.println("\n==================================");
                    System.out.println("       BALL LANDED ON: " + result);
                    System.out.println("==================================");

                    if (chosenNumber == result) {

                        int winnings = bet * 2;

                        credits += winnings;

                        System.out.println("\nCONGRATULATIONS! YOU WIN!");
                        System.out.println("Payout: " + winnings);
                    } else {

                        System.out.println("\nBETTER LUCK NEXT TIME!");
                        System.out.println("You lost " + bet + " credits.");
                    }

                    System.out.println("\nRemaining Credits: " + credits);

                    break;

                case 2:

                    playing = false;

                    System.out.println("\nThank you for playing!");
                    System.out.println("Player: " + playerName);
                    System.out.println("Final Credits: " + credits);

                    break;

                default:

                    System.out.println("Invalid choice!");

            }
        }

        System.out.println("\n========== GAME ENDED ==========");

        sc.close();
    }
}
