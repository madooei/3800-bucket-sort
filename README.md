# Bucket Sort

`BucketSort` sorts whole numbers from `0` to `k - 1` by distributing them into buckets of a given width, sorting each bucket with insertion sort, and joining the buckets in order. `CountingSort` sorts whole numbers by counting how many times each value appears. `StableCountingSort` sorts cards by rank, stably, with a `next` array computed from the counts. JUnit suites check each sort.

## Prerequisites

- JDK 17+
- The JUnit jar is already vendored in `lib/`; there is nothing to download.

## Repository layout

```plaintext
code/
  README.md
  .gitignore
  lib/
    junit-platform-console-standalone-6.1.0.jar
  src/
    main/
      list/
        List.java                 # the List ADT from the List ADT chapter
        ArrayList.java            # the array list from the List ADT chapter
        ArrayUtils.java           # selectionSort, and insertionSort on a List
      sorts/
        BucketSort.java           # bucket sort with insertion sort inside each bucket
        CountingSort.java         # counting sort for whole numbers
        StableCountingSort.java   # stable counting sort for cards
        Card.java                 # a card with a rank and a suit
      demo/                       # one demo per class you implement
        BucketSortDemo.java
        CountingSortDemo.java
        StableCountingSortDemo.java
    test/
      sorts/
        BucketSortTest.java
        CountingSortTest.java
        StableCountingSortTest.java
  scripts/
    test.sh                       # compile and run the JUnit tests
    run.sh                        # compile and run one demo
```

## How to compile and run

- `scripts/test.sh` — compiles everything and runs the full JUnit suite.
- `scripts/test.sh sorts.BucketSortTest` — compiles everything and runs only that test class.
- `scripts/run.sh demo.BucketSortDemo` — compiles everything and runs that one demo. Every class you implement has its own demo.

## Contents

- `list.List<T>` and `list.ArrayList<T>` — the List ADT and its array implementation from the List ADT chapter, copied so this code compiles and runs on its own. The buckets are lists.
- `list.ArrayUtils` — `selectionSort` from the List ADT chapter, and `insertionSort`, which sorts a `List` and keeps equal elements in their order. Both are complete. You do not implement them.
- `sorts.BucketSort` — `bucketSort(arr, k, width)`, for values from `0` to `k - 1`.
- `sorts.CountingSort` — `countingSort(arr, k)` for whole numbers.
- `sorts.StableCountingSort` — `countingSort(cards, k)`, which sorts cards by rank and keeps cards of the same rank in their order.
- `sorts.Card` — a card with a rank and a suit. The rank is the key that `countingSort` sorts by.
- `sorts.BucketSortTest`, `sorts.CountingSortTest`, and `sorts.StableCountingSortTest` — the tests for each class. The stability tests check that each slot holds the same object as expected.
- `demo.BucketSortDemo`, `demo.CountingSortDemo`, and `demo.StableCountingSortDemo` — one demo per class, each on an example from the notes.
