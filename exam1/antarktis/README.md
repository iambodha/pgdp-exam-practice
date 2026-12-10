# Exam 1 · Task 2 · Leben in der Antarktis (15 P.)

`./gradlew :antarktis:test` · code in `src/pgdp/antarktis/`

The template contains the classes `Penguin`, `Egg`, `Huddle` and `PenguLib`, some of them incomplete. Add attributes and methods as you need them. **Do not rename or remove** existing attributes or methods, and do not change any signature. `PenguLib` and `Huddle` are given and need no changes.

## Lieblingsfisch (1 P.)

Complete `Penguin` so that `getFavouriteFish()` and `setFavouriteFish(String)` work as a normal getter and setter.

## Pingu-Ei (3 P.)

Implement `mate(Penguin other)` in `Penguin` and `hatch()` in `Egg`. `mate` returns an egg of the two penguins. `hatch` returns the new penguin, whose favourite fish is the favourite fish of one of its parents. Pick which one with **`PenguLib.randomChoice(String, String)`**, called exactly once per hatch.

You may assume that `mate` is never called with the penguin itself, and that both parents always have a favourite fish.

## Family relations

For the following methods, assume every penguin with parents was created with `mate` and `hatch`. Each penguin is exactly one object, so you can compare penguins with `==`.

- **Eltern (2 P.):** `p1.isParentOf(p2)` is `true` exactly when p1 is a parent of p2.
- **Kinder (1 P.):** `p1.isChildOf(p2)` is `true` exactly when p1 is a child of p2.
- **Geschwister (2 P.):** `p1.isSiblingOf(p2)` is `true` exactly when p1 and p2 have at least one parent in common. Nobody is their own sibling, and penguins without parents are not siblings.
- **Großeltern (2 P.):** `p1.isGrandParentOf(p2)` is `true` exactly when p1 is a grandparent of p2.

## Huddle (2 P.)

As soon as the first penguin exists, there must be **exactly one** `Huddle` (Pinguinhaufen) shared by all penguins. `getHuddle()` returns it. `joinHuddle()` and `leaveHuddle()` keep its size correct. You may assume a penguin only joins when it is not in the huddle yet, and only leaves when it is.

## IDs (2 P.)

Make sure every penguin's `id` is set and different from every other penguin's, including hatched ones. Do not change `getId()`.

*Hint: handing out IDs is easier if you know how many penguins exist so far.*
