package sorts;

/** Stable counting sort, for cards sorted by rank. */
public final class StableCountingSort {

  private StableCountingSort() {
    // This class should not be instantiated!
  }

  // Sorts cards in ascending order of rank. Cards with the same rank keep
  // their order. Assumes every rank is from 0 to k - 1, and does not check it.
  public static void countingSort(Card[] cards, int k) {
    // count
    int[] count = new int[k];
    for (Card card : cards) {
      count[card.getRank()]++;
    }

    // where each key starts
    int[] next = new int[k];
    for (int key = 1; key < k; key++) {
      next[key] = next[key - 1] + count[key - 1];
    }

    // place each card
    Card[] output = new Card[cards.length];
    for (Card card : cards) {
      int key = card.getRank();
      output[next[key]] = card;
      next[key]++;
    }

    // copy back
    for (int i = 0; i < cards.length; i++) {
      cards[i] = output[i];
    }
  }
}
