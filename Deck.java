import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Deck {
    private List<Card> cards;

    public Deck() {
        cards = new ArrayList<>();
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King", "Ace"};

        for (String suit : suits) {
            for (String rank : ranks) {
                cards.add(new Card(suit, rank));
            }
        }
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }

    public Card drawRandomCard() {
        Random random = new Random();
        if (cards.isEmpty()) {
            return null;
        }
        return cards.remove(random.nextInt(cards.size()));
    }

    public void sort() {
        Collections.sort(cards, (c1, c2) -> {
            int suitComparison = c1.getSuit().compareTo(c2.getSuit());
            if (suitComparison != 0) {
                return suitComparison;
            }
            return c1.getRank().compareTo(c2.getRank());
        });
    }

    public List<Card> getCards() {
        return cards;
    }
}
