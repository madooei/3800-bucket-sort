package sorts;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

/** Tests for counting sort on whole numbers. */
public class CountingSortTest {

  // Sorts a copy of input with values from 0 to k - 1, and checks it against
  // expected.
  private void check(int[] input, int k, int[] expected) {
    int[] arr = input.clone();
    CountingSort.countingSort(arr, k);
    assertArrayEquals(expected, arr);
  }

  @Test
  public void emptyArrayStaysEmpty() {
    check(new int[] {}, 6, new int[] {});
  }

  @Test
  public void singleValueStaysPut() {
    check(new int[] {4}, 6, new int[] {4});
  }

  @Test
  public void quizScoresGetSorted() {
    check(new int[] {3, 5, 1, 3, 0, 5, 3, 2}, 6, new int[] {0, 1, 2, 3, 3, 3, 5, 5});
  }

  @Test
  public void allEqualValuesStayTheSame() {
    check(new int[] {3, 3, 3, 3}, 6, new int[] {3, 3, 3, 3});
  }

  @Test
  public void valuesWithZeroCountAreSkipped() {
    check(new int[] {9, 0, 5, 9, 0}, 10, new int[] {0, 0, 5, 9, 9});
  }

  @Test
  public void largestValueGetsSorted() {
    check(new int[] {5, 2, 5, 0}, 6, new int[] {0, 2, 5, 5});
  }
}
