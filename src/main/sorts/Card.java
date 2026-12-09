package sorts;

/** A playing card with a rank and a suit. The rank is the key to sort by. */
public class Card {
  private int rank;
  private char suit;

  public Card(int rank, char suit) {
    this.rank = rank;
    this.suit = suit;
  }

  public int getRank() {
    return rank;
  }

  public char getSuit() {
    return suit;
  }

  // Prints the rank followed by the suit, such as 7♥.
  @Override
  public String toString() {
    return Integer.toString(rank) + suit;
  }
}
