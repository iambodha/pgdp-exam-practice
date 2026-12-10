package pgdp.matchings;

public class Main {
    public static <T> MyList<MyList<T>> addToAll(MyList<MyList<T>> lists, T element) {
        MyList<MyList<T>> result = MyList.listFactory.create();
        for (MyList.Node<MyList<T>> n = lists.head; n != null; n = n.next) {
            MyList<T> inner = n.value.copy();
            inner.add(element);
            result.add(inner);
        }
        return result;
    }

    public static <A, B> MyList<MyList<Pair<A, B>>> matchings(MyList<A> a, MyList<B> b) {
        MyList<MyList<Pair<A, B>>> result = MyList.listFactory.create();
        if (a.isEmpty()) {
            result.add(MyList.listFactory.create());
            return result;
        }
        MyList<A> restA = a.copy();
        A first = restA.popHead();
        for (int i = 0; i < b.size(); i++) {
            Pair<B, MyList<B>> picked = b.pick(i);
            MyList<MyList<Pair<A, B>>> sub = matchings(restA, picked.getSecond());
            result.merge(addToAll(sub, new Pair<>(first, picked.getFirst())));
        }
        return result;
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
