package pgdp.matchings;

/** A singly linked list. Do not change the attributes or the signatures. */
public class MyList<T> {
    // Do not overwrite. Create new lists in your methods with listFactory.create().
    public static ListFactory listFactory = new ListFactory();

    public Node<T> head;

    public static class Node<T> {
        public T value;
        public Node<T> next;

        public Node(T value, Node<T> next) {
            this.value = value;
            this.next = next;
        }
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("TODO: isEmpty");
    }

    public void add(T value) {
        throw new UnsupportedOperationException("TODO: add");
    }

    public void merge(MyList<T> other) {
        throw new UnsupportedOperationException("TODO: merge");
    }

    public T popHead() {
        throw new UnsupportedOperationException("TODO: popHead");
    }

    public int size() {
        throw new UnsupportedOperationException("TODO: size");
    }

    public MyList<T> copy() {
        throw new UnsupportedOperationException("TODO: copy");
    }

    public Pair<T, MyList<T>> pick(int index) {
        throw new UnsupportedOperationException("TODO: pick");
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (Node<T> n = head; n != null; n = n.next) {
            sb.append(n.value).append(n.next == null ? "" : ", ");
        }
        return sb.append(']').toString();
    }
}
