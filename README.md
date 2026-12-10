# PGdP Exam Practice

Three practice exams for **Praktikum: Grundlagen der Programmierung (PGdP, TUM)**, three tasks each, built to feel like the Artemis exams. Every task has a starter template, public tests with points, and a reference solution on a separate branch.

> The tasks are modelled on three past PGdP Artemis exams. The task texts, templates, tests and solutions in this repo were rewritten from scratch for practice. They are not the official material, and the hidden Artemis tests were stricter in places.

| Exam | Task 1 | Task 2 | Task 3 | Points |
| --- | --- | --- | --- | --- |
| **1** | [QuanTUM](exam1/quantum/README.md) · classes from a UML diagram, complex numbers (10 P.) | [Leben in der Antarktis](exam1/antarktis/README.md) · object references, family trees, `static` (15 P.) | [TUMobile](exam1/tumobile/README.md) · **you write the JUnit tests** that catch faulty cars (15 P.) | 40 |
| **2** | [TUMobile Revisited](exam2/vehicles/README.md) · interfaces, `default` methods, enums, inheritance, singleton (15 P.) | [Matchings](exam2/matchings/README.md) · linked list, generics, recursion (15 P.) | [Angeln](exam2/angeln/README.md) · 2D arrays, backtracking (10 P.) | 40 |
| **3** | [Threads](exam3/threads/README.md) · threads, `join`, `Semaphore`, interrupts (15 P.) | [Debug](exam3/debug/README.md) · find and fix the bugs in a booking system (10 P.) | [Artemis](exam3/artemis/README.md) · **streams only**, no loops (15 P.) | 40 |

## Setup

You need **Git** and any IDE. JDK 25 is downloaded automatically if you don't have it.

```bash
git clone <this-repo-url>
cd pgdp-exam-practice
./gradlew exam1          # Windows: gradlew.bat exam1
```

The first run takes a minute. You'll see `BUILD SUCCESSFUL` and almost every test `FAILED`, which is correct, because nothing is solved yet.

### IntelliJ IDEA

1. **File → Open**, select this folder, **Open as Project**, **Trust**. Wait for the Gradle sync to finish.
2. The run menu at the top right has **Exam 1**, **Exam 2** and **Exam 3**. The green ▶ runs all tests of that exam, and the test tree shows the points per test.
3. To run a single task, open the Gradle tool window (elephant icon on the right) → *pgdp exam* → e.g. `:quantum` → `test`. Or right-click the task's `test` folder → **Run Tests**.
4. Every task has a `Main` class with a `main` method for trying things by hand. The other classes have no `main`, so don't run those directly.

## Taking an exam

- Set a timer. A real PGdP exam is around 120 minutes for its three tasks. Doing one task in 40 minutes is a good pace.
- Read the task's `README.md`, implement the `TODO`s under `src/`, and keep public signatures as they are.
- Run the tests whenever you like: `./gradlew exam1`, or a single task with `./gradlew :quantum:test`. Each test name ends with its points, e.g. `ComplexNumber multiply (2 P.) PASSED`.
- Each task is its own Gradle module, so a compile error in one task does not break the others.

| Task | Gradle command |
| --- | --- |
| Exam 1 | `:quantum:test` · `:antarktis:test` · `:tumobile:test` |
| Exam 2 | `:vehicles:test` · `:matchings:test` · `:angeln:test` |
| Exam 3 | `:threads:test` · `:debug:test` · `:artemis:test` |

## Solutions

The reference solutions are on the **`solutions`** branch. Look only after you're done:

```bash
git stash            # keep your own work
git switch solutions
git switch main && git stash pop   # back to your work
```

## Layout

```
exam1/quantum/     README.md (task), src/ (template), test/ (public tests)
exam1/antarktis/   ...
...
.run/              IntelliJ run configurations Exam 1–3
```
