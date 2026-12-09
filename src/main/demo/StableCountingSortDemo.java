package demo;

import java.util.Arrays;
import sorts.Card;
import sorts.StableCountingSort;

/** A demo of StableCountingSort on the hand of cards the notes sort. */
public final class StableCountingSortDemo {

  private StableCountingSortDemo() {
    // This class should not be instantiated!
  }

  public static void main(String[] args) {
    Card[] hand = {
      new Card(7, '♥'), new Card(3, '♣'), new Card(7, '♠'), new Card(2, '♦'),
      new Card(9, '♥'), new Card(3, '♥'), new Card(7, '♣')
    };
    System.out.println("hand before:   " + Arrays.toString(hand));

    // Ranks from 1 to 13, so k is 14.
    // Expect [2♦, 3♣, 3♥, 7♥, 7♠, 7♣, 9♥]: the 7s keep their order.
    StableCountingSort.countingSort(hand, 14);
    System.out.println("hand after:    " + Arrays.toString(hand));
  }
}
