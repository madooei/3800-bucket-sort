package sorts;

/** Counting sort, for whole numbers and for cards sorted by rank. */
public final class CountingSort {

  private CountingSort() {
    // This class should not be instantiated!
  }

  // Sorts arr in ascending order. Assumes every value in arr is from 0 to
  // k - 1, and does not check it.
  public static void countingSort(int[] arr, int k) {
    int[] count = new int[k];
    for (int value : arr) {
      count[value]++;
    }

    int next = 0;
    for (int value = 0; value < k; value++) {
      for (int c = 0; c < count[value]; c++) {
        arr[next] = value;
        next++;
      }
    }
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
