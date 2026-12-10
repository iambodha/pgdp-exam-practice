package pgdp.matchings;

public class Main {
    public static <T> MyList<MyList<T>> addToAll(MyList<MyList<T>> lists, T element) {
        throw new UnsupportedOperationException("TODO: addToAll");
    }

    public static <A, B> MyList<MyList<Pair<A, B>>> matchings(MyList<A> a, MyList<B> b) {
        throw new UnsupportedOperationException("TODO: matchings");
    }

    /** Not graded. In here you may use new MyList<>() directly. */
    public static void main(String[] args) {
        MyList<Integer> a = new MyList<>();
        a.add(1);
        a.add(2);
        a.add(3);
        MyList<String> b = new MyList<>();
        b.add("a");
        b.add("b");
        b.add("c");
        System.out.println(matchings(a, b)); // 6 matchings, e.g. [(1, a), (2, b), (3, c)]
    }
}
