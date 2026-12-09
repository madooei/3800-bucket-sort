package sorts;

/** Counting sort for whole numbers. */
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
      for (int counter = 0; counter < count[value]; counter++) {
        arr[next++] = value;
      }
    }
  }
}
