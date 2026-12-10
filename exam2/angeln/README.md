# Exam 2 · Task 3 · Angeln (10 P.)

`./gradlew :angeln:test` · code in `src/pgdp/angeln/Main.java`

A map is a two-dimensional Java array `MapItem[][]`. It contains empty fields, igloos and fishing holes: `MapItem.EMPTY`, `MapItem.IGLOO` and `MapItem.FISHING_HOLE`. A map does **not** have to be rectangular.

## Validation

1. **countIgloos (2 P.):** returns the number of igloos on the map.
2. **isValidSettlement (2 P.):** a map is a valid settlement if it is a **square** and contains exactly as many igloos as its side length. One row and one array element each count as one unit of length.
3. **isValidFishingHoleConstruction (2 P.):** a construction is valid if every row and every column contains **at most one** fishing hole. You may assume the map is a valid settlement.

## Löcher bohren (4 P.)

The goal is to place fishing holes in a valid settlement so that every row and every column contains **exactly one** hole, which means exactly one hole for every igloo. At the start there are no holes. A hole can only go on a field without an igloo.

`makeHoles(MapItem[][] map, int row, int column)` returns a `Pair<Boolean, MapItem[][]>`:

- the first value says whether the holes can be placed like this;
- the second value is the map with the placed holes;
- if no placement is possible, the first value is `false` and the second value doesn't matter.

Proceed like this (backtracking):

- Start with `makeHoles(map, 0, 0)`.
- In each row, try to drill the hole at the given position. If that works, place it and continue with the next row, from there with the row after that, and so on. If that leads to a solution, you're done. If not, undo the change and try the next possible position.
- If a row has no possible position, this branch cannot be solved.
- Once every row has a hole, you're done.

The maps passed to `makeHoles` are never larger than 5×5.
