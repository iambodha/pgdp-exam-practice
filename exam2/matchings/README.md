# Exam 2 · Task 2 · Matchings (15 P.)

`./gradlew :matchings:test` · code in `src/pgdp/matchings/`

## MyList

First, implement a singly linked list. Elements are `Node`s with `value` and `next`, and `head` points to the first node.

> **Important:** inside the methods you implement, always create new `MyList` instances with **`MyList.listFactory.create()`**, never with `new MyList<>()`. The attribute `listFactory` is already initialised and must not be overwritten. The tests check this. Only in `main` may you use the constructor directly.

1. **isEmpty (1 P.):** `true` if the list is empty, otherwise `false`.
2. **add (1 P.):** appends a new element at the end.
3. **merge (2 P.):** `a.merge(b)` appends the elements of `b` to `a` while keeping their order. `b` is not needed afterwards and may be changed or linked in any way. Example: `[1, 2, 3]` merged with `[4, 5, 6]` gives `[1, 2, 3, 4, 5, 6]`.
4. **popHead (1 P.):** removes the first element and returns it. Returns `null` for an empty list.
5. **size (1 P.):** returns the number of elements. You may not add an attribute that stores the size.
6. **copy (2 P.):** returns a copy that is independent of the original, so operations on the copy don't affect the original.
7. **pick(int index) (2 P.):** returns a `Pair` whose first value is the element at `index` and whose second value is a **new, independent** list without that element, in the original order. The original list stays unchanged. The index is always valid.

## Main

Given two lists of equal length, e.g. A = 1, 2, 3 and B = a, b, c, a **matching** combines every element of A with exactly one element of B, for example (1, a), (2, b), (3, c). A matching is a list of `Pair`s.

8. **addToAll (2 P.):** gets a list of lists and an element. Returns a new list of lists in which the element is **appended** to each inner list. The input lists stay unchanged.

   ```
   addToAll([[1], [2, 3], []], 7)  →  [[1, 7], [2, 3, 7], [7]]
   ```

9. **matchings (3 P.):** returns all matchings of two lists (mathematically, all bijections from A to B). If both lists are empty, there is exactly one matching: the empty one. Otherwise, combine the first element of A with each element of B. For each such pair, compute all matchings of the remaining elements of A and B, add the pair to each of them, and merge all partial results.

   The order of the pairs inside a matching and the order of the matchings don't matter.

   ```
   matchings([1, 2], [a, b])  →  [[(1, a), (2, b)], [(1, b), (2, a)]]
   ```
