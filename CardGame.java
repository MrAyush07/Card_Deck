import java.util.Scanner;

public class CardGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Deck deck = new Deck();
        deck.shuffle();

        System.out.println("Welcome to the Card Game!");
        String choice;

        do {
            System.out.println("Choose an option: (draw, sort, exit)");
            choice = scanner.nextLine();

            switch (choice.toLowerCase()) {
                case "draw":
                    Card drawnCard = deck.drawRandomCard();
                    if (drawnCard != null) {
                        System.out.println("You drew: " + drawnCard);
                    } else {
                        System.out.println("No cards left in the deck!");
                    }
                    break;
                case "sort":
                    deck.sort();
                    System.out.println("Deck sorted!");
                    break;
                case "exit":
                    System.out.println("Thanks for playing!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose again.");
            }
        } while (!choice.equalsIgnoreCase("exit"));

        scanner.close();
    }
}
