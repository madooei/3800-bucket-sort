package list;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

/** Tests for ArrayUtils.insertionSort. */
public class ArrayUtilsTest {

  // A person compared by age only, so two people with the same age are equal
  // to the sort but are still two different objects.
  private static class Person implements Comparable<Person> {
    private int age;

    Person(int age) {
      this.age = age;
    }

    @Override
    public int compareTo(Person other) {
      return Integer.compare(age, other.age);
    }
  }

  // Builds an ArrayList that holds the given values in order.
  private static <T> List<T> listOf(T[] values) {
    List<T> list = new ArrayList<>();
    for (T value : values) {
      list.add(value);
    }
    return list;
  }

  // Sorts list and checks that each slot holds the same object as expected.
  private static <T extends Comparable<T>> void check(List<T> list, T[] expected) {
    ArrayUtils.insertionSort(list);
    assertEquals(expected.length, list.size());
    for (int i = 0; i < expected.length; i++) {
      assertSame(expected[i], list.get(i), "wrong element at index " + i);
    }
  }

  @Test
  public void insertionSortOfEmptyListLeavesItEmpty() {
    List<Integer> list = new ArrayList<>();
    ArrayUtils.insertionSort(list);
    assertEquals(0, list.size());
  }

  @Test
  public void insertionSortOfOneElementLeavesItInPlace() {
    Integer[] values = {42};
    check(listOf(values), new Integer[] {values[0]});
  }

  @Test
  public void insertionSortOfReversedListSortsIt() {
    Integer[] values = {5, 4, 3, 2, 1};
    check(listOf(values), new Integer[] {values[4], values[3], values[2], values[1], values[0]});
  }

  @Test
  public void insertionSortOfUnsortedListSortsIt() {
    Integer[] values = {38, 8, 67, 29, 75};
    check(listOf(values), new Integer[] {values[1], values[3], values[0], values[2], values[4]});
  }

  @Test
  public void insertionSortKeepsEqualElementsInInputOrder() {
    Person first34 = new Person(34);
    Person second34 = new Person(34);
    Person only31 = new Person(31);
    check(listOf(new Person[] {first34, second34, only31}),
        new Person[] {only31, first34, second34});
  }

  @Test
  public void insertionSortKeepsManyEqualElementsInInputOrder() {
    Person first34 = new Person(34);
    Person only61 = new Person(61);
    Person second34 = new Person(34);
    Person first8 = new Person(8);
    Person third34 = new Person(34);
    Person second8 = new Person(8);
    check(listOf(new Person[] {first34, only61, second34, first8, third34, second8}),
        new Person[] {first8, second8, first34, second34, third34, only61});
  }
}
