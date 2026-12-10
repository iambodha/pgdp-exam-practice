# Exam 3 · Task 3 · Artemis (15 P.)

`./gradlew :artemis:test` · code in `src/pgdp/artemis/service/StatisticService.java`

> ⚠ **Streams only.** A single `for`, `while` or `do` loop anywhere in `StatisticService` gives **0 points for the whole task**. The tests check this.

We analyse a small part of the Artemis domain.

**Domain (`pgdp.artemis.domain`)**

- **Course:** a name, `startDate` and `endDate` (`ZonedDateTime`), the instructors (`Set<User> instructors`), the students (`Set<User> students`) and the exercises (`Set<Exercise> exercises`). An instructor of one course can be a student in another.
- **Exercise:** the abstract base class with a `name` and the maximum points `maxPoints` (always > 0).
  - **ProgrammingExercise** adds `programmingLanguage` of the enum type `ProgrammingLanguage`.
  - **QuizExercise** has no further relevant attributes.
- **User:** `login`, `firstName`, `lastName`, `email`, `imageUrl`.
- **Result:** the current result of one participant (`participant`) in one exercise (`exercise`) with the reached `points`. There is at most one result per student and exercise.
  - A result only exists once a student has taken part in the exercise. No result means 0 points.
  - Instructors can also have results in their own courses.

**Root (`pgdp.artemis`).** `Artemis` holds sets of `courses`, `exercises`, `results` and `users`, and creates its `StatisticService`. Only change `StatisticService`, and keep all signatures.

Users are identified by their `login`. If no user has the given login, return the empty or zero result.

## Methods

1. **getCurrentlyActiveCourses (1.5 P.):** all courses running right now, i.e. the current time lies between start and end date. Use `ZonedDateTime.now()`, `isBefore` and `isAfter`.
2. **getInstructorsOfCourses(Set\<Course\>) (1.5 P.):** all instructors of the given courses.
3. **getCoursesWithAtLeastXStudents(int x) (1.5 P.):** all courses with at least `x` students. Courses with exactly `x` are included.
4. **getXBiggestCourses(int x) (2 P.):** the `x` biggest courses by number of students, sorted **descending**. If there are fewer, return all of them. The order of equally big courses doesn't matter.
5. **getAllPointsOfUser(String login) (1.5 P.):** the sum of all points the user has reached, whether as a student or an instructor.
6. **getExercisesForStudent(String login) (1 P.):** all exercises of all courses in which the user is enrolled **as a student**.
7. **getAverageScoreOfStudent(String login) (2 P.):** the average score over all exercises the student took part in or could have taken part in, i.e. all exercises of their courses as a student. The score of one exercise is points / maxPoints, so 5 of 10 points is 0.5. Missing results count as 0. If no sensible value can be computed, return 0.
8. **getStudentProgrammingParticipationsPerLanguage(String login) (2 P.):** a map from programming language to the number of the student's participations in programming exercises of that language. It only contains languages the student had a chance to use: if none of their courses (as a student) has a RUST exercise, the key RUST must not appear. A participation means a result exists.
9. **getExercisesPerInstructor() (2 P.):** a map from each instructor to the list of exercises they created. An instructor created an exercise if it belongs to a course where they are an instructor. Only instructors are keys, never users who are only students. The order inside the lists doesn't matter.
