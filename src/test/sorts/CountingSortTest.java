package sorts;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

/** Tests for counting sort, on whole numbers and on cards. */
public class CountingSortTest {

  // Sorts a copy of input with values from 0 to k - 1, and checks it against
  // expected.
  private void check(int[] input, int k, int[] expected) {
    int[] arr = input.clone();
    CountingSort.countingSort(arr, k);
    assertArrayEquals(expected, arr);
  }

  // Sorts a copy of input with ranks from 0 to k - 1, and checks that each slot
  // holds the same card object as expected, not only a card of the same rank.
  private void checkCards(Card[] input, int k, Card[] expected) {
    Card[] cards = input.clone();
    CountingSort.countingSort(cards, k);
    for (int i = 0; i < expected.length; i++) {
      assertSame(expected[i], cards[i], "wrong card at slot " + i);
    }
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

  @Test
  public void emptyHandStaysEmpty() {
    checkCards(new Card[] {}, 14, new Card[] {});
  }

  @Test
  public void singleCardStaysPut() {
    Card sevenOfHearts = new Card(7, '♥');
    checkCards(new Card[] {sevenOfHearts}, 14, new Card[] {sevenOfHearts});
  }

  @Test
  public void handIsSortedByRank() {
    Card[] hand = {
      new Card(7, '♥'), new Card(3, '♣'), new Card(7, '♠'), new Card(2, '♦'),
      new Card(9, '♥'), new Card(3, '♥'), new Card(7, '♣')
    };
    CountingSort.countingSort(hand, 14);
    int[] ranks = new int[hand.length];
    for (int i = 0; i < hand.length; i++) {
      ranks[i] = hand[i].getRank();
    }
    assertArrayEquals(new int[] {2, 3, 3, 7, 7, 7, 9}, ranks);
  }

  @Test
  public void cardsWithEqualRanksKeepInputOrder() {
    Card sevenOfHearts = new Card(7, '♥');
    Card threeOfClubs = new Card(3, '♣');
    Card sevenOfSpades = new Card(7, '♠');
    Card twoOfDiamonds = new Card(2, '♦');
    Card nineOfHearts = new Card(9, '♥');
    Card threeOfHearts = new Card(3, '♥');
    Card sevenOfClubs = new Card(7, '♣');
    checkCards(
        new Card[] {sevenOfHearts, threeOfClubs, sevenOfSpades, twoOfDiamonds,
            nineOfHearts, threeOfHearts, sevenOfClubs},
        14,
        new Card[] {twoOfDiamonds, threeOfClubs, threeOfHearts, sevenOfHearts,
            sevenOfSpades, sevenOfClubs, nineOfHearts});
  }

  @Test
  public void binaryKeysAreSortedStably() {
    Card zeroOfHearts = new Card(0, '♥');
    Card oneOfClubs = new Card(1, '♣');
    Card oneOfSpades = new Card(1, '♠');
    Card zeroOfDiamonds = new Card(0, '♦');
    Card oneOfHearts = new Card(1, '♥');
    Card zeroOfClubs = new Card(0, '♣');
    Card oneOfDiamonds = new Card(1, '♦');
    checkCards(
        new Card[] {zeroOfHearts, oneOfClubs, oneOfSpades, zeroOfDiamonds,
            oneOfHearts, zeroOfClubs, oneOfDiamonds},
        2,
        new Card[] {zeroOfHearts, zeroOfDiamonds, zeroOfClubs, oneOfClubs,
            oneOfSpades, oneOfHearts, oneOfDiamonds});
  }

  @Test
  public void threeKeysAreSortedStably() {
    Card twoOfSpades = new Card(2, '♠');
    Card zeroOfHearts = new Card(0, '♥');
    Card oneOfClubs = new Card(1, '♣');
    Card twoOfDiamonds = new Card(2, '♦');
    Card zeroOfClubs = new Card(0, '♣');
    Card oneOfHearts = new Card(1, '♥');
    Card zeroOfSpades = new Card(0, '♠');
    checkCards(
        new Card[] {twoOfSpades, zeroOfHearts, oneOfClubs, twoOfDiamonds,
            zeroOfClubs, oneOfHearts, zeroOfSpades},
        3,
        new Card[] {zeroOfHearts, zeroOfClubs, zeroOfSpades, oneOfClubs,
            oneOfHearts, twoOfSpades, twoOfDiamonds});
  }

  @Test
  public void largeHandWithManyEqualRanksIsSortedStably() {
    char[] suits = {'♣', '♦', '♥', '♠'};
    Card[] input = new Card[52];
    Card[] expected = new Card[52];
    for (int i = 0; i < 52; i++) {
      int rank = 13 - i % 13;
      input[i] = new Card(rank, suits[i / 13]);
      expected[(rank - 1) * 4 + i / 13] = input[i];
    }
    checkCards(input, 14, expected);
  }
}
