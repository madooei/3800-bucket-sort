package sorts;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

/** Tests for bucket sort. */
public class BucketSortTest {

  // Sorts a copy of input with values from 0 to k - 1 and buckets of the given
  // width, and checks it against expected.
  private void check(int[] input, int k, int width, int[] expected) {
    int[] arr = input.clone();
    BucketSort.bucketSort(arr, k, width);
    assertArrayEquals(expected, arr);
  }

  @Test
  public void emptyArrayStaysEmpty() {
    check(new int[] {}, 100, 10, new int[] {});
  }

  @Test
  public void singleValueStaysPut() {
    check(new int[] {42}, 100, 10, new int[] {42});
  }

  @Test
  public void oneValuePerBucketGetsSorted() {
    check(new int[] {75, 8, 38, 12}, 100, 10, new int[] {8, 12, 38, 75});
  }

  @Test
  public void valuesInOneBucketGetSorted() {
    check(new int[] {38, 34, 39, 31, 30}, 100, 10, new int[] {30, 31, 34, 38, 39});
  }

  @Test
  public void agesGetSorted() {
    check(new int[] {38, 8, 67, 29, 75, 12, 34, 61}, 100, 10,
        new int[] {8, 12, 29, 34, 38, 61, 67, 75});
  }

  @Test
  public void duplicateValuesGetSorted() {
    check(new int[] {34, 61, 34, 8, 61, 34}, 100, 10, new int[] {8, 34, 34, 34, 61, 61});
  }

  @Test
  public void smallestAndLargestValuesGetSorted() {
    check(new int[] {99, 50, 0}, 100, 10, new int[] {0, 50, 99});
  }

  @Test
  public void widthThatDoesNotDivideKGetsSorted() {
    check(new int[] {95, 38, 91, 8, 67, 29}, 100, 30, new int[] {8, 29, 38, 67, 91, 95});
  }

  @Test
  public void widthOneGetsSorted() {
    check(new int[] {3, 5, 1, 3, 0, 5, 3, 2}, 6, 1, new int[] {0, 1, 2, 3, 3, 3, 5, 5});
  }

  @Test
  public void widthKPutsEveryValueInOneBucket() {
    check(new int[] {38, 8, 67, 29, 75, 12, 34, 61}, 100, 100,
        new int[] {8, 12, 29, 34, 38, 61, 67, 75});
  }

  @Test
  public void largeArrayWithSeveralValuesPerBucketGetsSorted() {
    int[] input = new int[200];
    int[] expected = new int[200];
    for (int i = 0; i < input.length; i++) {
      input[i] = 199 - i;
      expected[i] = i;
    }
    check(input, 200, 10, expected);
  }
}
