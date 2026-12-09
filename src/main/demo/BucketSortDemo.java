package demo;

import java.util.Arrays;
import sorts.BucketSort;

/** A demo of BucketSort on the ages the notes sort. */
public final class BucketSortDemo {

  private BucketSortDemo() {
    // This class should not be instantiated!
  }

  public static void main(String[] args) {
    int[] ages = {38, 8, 67, 29, 75, 12, 34, 61};
    System.out.println("before: " + Arrays.toString(ages));

    // Ages from 0 to 99, one bucket per decade.
    // Expect [8, 12, 29, 34, 38, 61, 67, 75].
    BucketSort.bucketSort(ages, 100, 10);
    System.out.println("after:  " + Arrays.toString(ages));
  }
}
