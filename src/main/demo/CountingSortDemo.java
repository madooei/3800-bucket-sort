package demo;

import java.util.Arrays;
import sorts.Card;
import sorts.CountingSort;

/** A demo of CountingSort on the quiz scores and the hand of cards the notes sort. */
public final class CountingSortDemo {

  private CountingSortDemo() {
    // This class should not be instantiated!
  }

  public static void main(String[] args) {
    int[] scores = {3, 5, 1, 3, 0, 5, 3, 2};
    System.out.println("scores before: " + Arrays.toString(scores));

    // Scores from 0 to 5. Expect [0, 1, 2, 3, 3, 3, 5, 5].
    CountingSort.countingSort(scores, 6);
    System.out.println("scores after:  " + Arrays.toString(scores));

    Card[] hand = {
      new Card(7, '♥'), new Card(3, '♣'), new Card(7, '♠'), new Card(2, '♦'),
      new Card(9, '♥'), new Card(3, '♥'), new Card(7, '♣')
    };
    System.out.println("hand before:   " + Arrays.toString(hand));

    // Ranks from 1 to 13, so k is 14.
    // Expect [2♦, 3♣, 3♥, 7♥, 7♠, 7♣, 9♥]: the 7s keep their order.
    CountingSort.countingSort(hand, 14);
    System.out.println("hand after:    " + Arrays.toString(hand));
  }
}
