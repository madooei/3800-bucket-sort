package demo;

import java.util.Arrays;
import sorts.CountingSort;

/** A demo of CountingSort on the quiz scores the notes sort. */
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
  }
}
