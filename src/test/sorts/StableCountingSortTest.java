package sorts;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

/** Tests for stable counting sort on cards. */
public class StableCountingSortTest {

  // Sorts a copy of input with ranks from 0 to k - 1, and checks that each slot
  // holds the same card object as expected, not only a card of the same rank.
  private void checkCards(Card[] input, int k, Card[] expected) {
    Card[] cards = input.clone();
    StableCountingSort.countingSort(cards, k);
    for (int i = 0; i < expected.length; i++) {
      assertSame(expected[i], cards[i], "wrong card at slot " + i);
    }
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
    StableCountingSort.countingSort(hand, 14);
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
