package sorts;

import list.ArrayList;
import list.ArrayUtils;
import list.List;

/** Bucket sort for whole numbers from 0 to k - 1. */
public final class BucketSort {

  private BucketSort() {
    // This class should not be instantiated!
  }

  // Sorts arr in ascending order, using buckets of the given width. Assumes
  // every value in arr is from 0 to k - 1, and does not check it.
  @SuppressWarnings("unchecked")
  public static void bucketSort(int[] arr, int k, int width) {
    int numBuckets = (k + width - 1) / width;
    List<Integer>[] buckets = (List<Integer>[]) new List[numBuckets];
    for (int b = 0; b < numBuckets; b++) {
      buckets[b] = new ArrayList<>();
    }

    // distribute
    for (int value : arr) {
      buckets[value / width].add(value);
    }

    // sort each bucket
    for (List<Integer> bucket : buckets) {
      ArrayUtils.insertionSort(bucket);
    }

    // join
    int next = 0;
    for (List<Integer> bucket : buckets) {
      for (int i = 0; i < bucket.size(); i++) {
        arr[next++] = bucket.get(i);
      }
    }
  }
}
