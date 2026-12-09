package demo;

import list.ArrayList;
import list.ArrayUtils;
import list.List;

/** A demo of ArrayUtils.insertionSort on one bucket of ages. */
public final class ArrayUtilsDemo {

  private ArrayUtilsDemo() {
    // This class should not be instantiated!
  }

  public static void main(String[] args) {
    List<Integer> bucket = new ArrayList<>();
    bucket.add(38);
    bucket.add(34);
    bucket.add(31);
    System.out.println("before: " + toString(bucket));

    // Expect [31, 34, 38].
    ArrayUtils.insertionSort(bucket);
    System.out.println("after:  " + toString(bucket));
  }

  // Our List has no toString, so this builds one like [31, 34, 38].
  private static String toString(List<Integer> list) {
    String result = "[";
    for (int i = 0; i < list.size(); i++) {
      if (i > 0) {
        result += ", ";
      }
      result += list.get(i);
    }
    return result + "]";
  }
}
