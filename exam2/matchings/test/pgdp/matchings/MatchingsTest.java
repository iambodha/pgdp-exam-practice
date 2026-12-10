package pgdp.matchings;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(5)
@DisplayName("Exam 2 · Task 2 · Matchings (15 P.)")
class MatchingsTest {
    private static final ListFactory ORIGINAL_FACTORY = MyList.listFactory;

    /** Counts how often the factory is used, so the tests can check that you create lists with it. */
    static class CountingFactory extends ListFactory {
        int created;

        @Override
        public <T> MyList<T> create() {
            created++;
            return super.create();
        }
    }

    @AfterEach
    void restoreFactory() {
        MyList.listFactory = ORIGINAL_FACTORY;
    }

    @SafeVarargs
    private static <T> MyList<T> list(T... values) {
        MyList<T> l = new MyList<>();
        MyList.Node<T> tail = null;
        for (T v : values) {
            MyList.Node<T> n = new MyList.Node<>(v, null);
            if (tail == null) {
                l.head = n;
            } else {
                tail.next = n;
            }
            tail = n;
        }
        return l;
    }

    private static <T> List<T> values(MyList<T> l) {
        assertNotNull(l, "a list must not be null");
        List<T> result = new ArrayList<>();
        for (MyList.Node<T> n = l.head; n != null; n = n.next) {
            result.add(n.value);
        }
        return result;
    }

    @Test
    @DisplayName("1 isEmpty (1 P.)")
    void isEmpty() {
        assertTrue(list().isEmpty());
        assertFalse(list(1).isEmpty());
    }

    @Test
    @DisplayName("2 add appends at the end (1 P.)")
    void add() {
        MyList<Integer> l = list();
        l.add(1);
        l.add(2);
        l.add(3);
        assertEquals(List.of(1, 2, 3), values(l));
    }

    @Test
    @DisplayName("3 merge, also with empty lists (2 P.)")
    void merge() {
        MyList<Integer> a = list(1, 2, 3);
        a.merge(list(4, 5, 6));
        assertEquals(List.of(1, 2, 3, 4, 5, 6), values(a));

        MyList<Integer> empty = list();
        empty.merge(list(7, 8));
        assertEquals(List.of(7, 8), values(empty));

        MyList<Integer> b = list(9);
        b.merge(list());
        assertEquals(List.of(9), values(b));
    }

    @Test
    @DisplayName("4 popHead (1 P.)")
    void popHead() {
        MyList<String> l = list("a", "b");
        assertEquals("a", l.popHead());
        assertEquals(List.of("b"), values(l));
        assertEquals("b", l.popHead());
        assertNull(l.popHead());
        assertTrue(l.isEmpty());
    }

    @Test
    @DisplayName("5 size without a size attribute (1 P.)")
    void size() {
        for (Field f : MyList.class.getDeclaredFields()) {
            assertFalse(!Modifier.isStatic(f.getModifiers()) && !f.getName().equals("head"),
                    "MyList must not get new attributes such as " + f.getName());
        }
        assertEquals(0, list().size());
        assertEquals(4, list(1, 2, 3, 4).size());
    }

    @Test
    @DisplayName("6 copy is independent and uses listFactory (2 P.)")
    void copy() {
        CountingFactory factory = new CountingFactory();
        MyList.listFactory = factory;
        MyList<Integer> original = list(1, 2, 3);
        MyList<Integer> copy = original.copy();
        assertTrue(factory.created > 0, "copy must create its list with listFactory.create()");
        assertNotSame(original, copy);
        assertEquals(List.of(1, 2, 3), values(copy));
        copy.add(4);
        copy.head.value = 99;
        assertEquals(List.of(1, 2, 3), values(original), "changing the copy must not change the original");
        assertTrue(list().copy().isEmpty());
    }

    @Test
    @DisplayName("7 pick (2 P.)")
    void pick() {
        MyList<Integer> original = list(10, 20, 30, 40);
        Pair<Integer, MyList<Integer>> picked = original.pick(2);
        assertEquals(30, picked.getFirst());
        assertEquals(List.of(10, 20, 40), values(picked.getSecond()));
        assertEquals(List.of(10, 20, 30, 40), values(original), "pick must not change the original list");
        picked.getSecond().head.value = 99;
        assertEquals(10, original.head.value, "the new list must be independent of the original");

        assertEquals(10, original.pick(0).getFirst());
        assertEquals(List.of(20, 30, 40), values(original.pick(0).getSecond()));
        assertEquals(List.of(10, 20, 30), values(original.pick(3).getSecond()));
    }

    @Test
    @DisplayName("8 addToAll (2 P.)")
    void addToAll() {
        MyList<MyList<Integer>> input = list(list(1), list(2, 3), list());
        MyList<MyList<Integer>> result = Main.addToAll(input, 7);
        List<List<Integer>> got = new ArrayList<>();
        for (MyList<Integer> inner : values(result)) {
            got.add(values(inner));
        }
        assertEquals(List.of(List.of(1, 7), List.of(2, 3, 7), List.of(7)), got);
        assertEquals(List.of(1), values(input.head.value), "addToAll must not change the input lists");
        assertTrue(Main.addToAll(list(), 7).isEmpty());
    }

    private static <A, B> Set<Set<Pair<A, B>>> asSets(MyList<MyList<Pair<A, B>>> matchings) {
        Set<Set<Pair<A, B>>> result = new HashSet<>();
        for (MyList<Pair<A, B>> m : values(matchings)) {
            result.add(new HashSet<>(values(m)));
        }
        return result;
    }

    @Test
    @DisplayName("9 matchings (3 P.)")
    void matchings() {
        MyList<MyList<Pair<Integer, String>>> none = Main.matchings(list(), list());
        assertEquals(1, values(none).size(), "two empty lists have exactly one matching: the empty one");
        assertTrue(values(none).get(0).isEmpty());

        assertEquals(Set.of(Set.of(new Pair<>(1, "a"))), asSets(Main.matchings(list(1), list("a"))));

        MyList<MyList<Pair<Integer, String>>> all = Main.matchings(list(1, 2, 3), list("a", "b", "c"));
        assertEquals(6, values(all).size());
        Set<Set<Pair<Integer, String>>> expected = Set.of(
                Set.of(new Pair<>(1, "a"), new Pair<>(2, "b"), new Pair<>(3, "c")),
                Set.of(new Pair<>(1, "a"), new Pair<>(2, "c"), new Pair<>(3, "b")),
                Set.of(new Pair<>(1, "b"), new Pair<>(2, "a"), new Pair<>(3, "c")),
                Set.of(new Pair<>(1, "b"), new Pair<>(2, "c"), new Pair<>(3, "a")),
                Set.of(new Pair<>(1, "c"), new Pair<>(2, "a"), new Pair<>(3, "b")),
                Set.of(new Pair<>(1, "c"), new Pair<>(2, "b"), new Pair<>(3, "a")));
        assertEquals(expected, asSets(all));
        assertEquals(24, values(Main.matchings(list(1, 2, 3, 4), list(5, 6, 7, 8))).size());
    }
}
