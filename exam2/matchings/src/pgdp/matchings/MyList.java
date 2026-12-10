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
        return head == null;
    }

    public void add(T value) {
        Node<T> node = new Node<>(value, null);
        if (head == null) {
            head = node;
            return;
        }
        Node<T> tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }
        tail.next = node;
    }

    public void merge(MyList<T> other) {
        if (head == null) {
            head = other.head;
            return;
        }
        Node<T> tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }
        tail.next = other.head;
    }

    public T popHead() {
        if (head == null) {
            return null;
        }
        T value = head.value;
        head = head.next;
        return value;
    }

    public int size() {
        int count = 0;
        for (Node<T> n = head; n != null; n = n.next) {
            count++;
        }
        return count;
    }

    public MyList<T> copy() {
        MyList<T> result = listFactory.create();
        for (Node<T> n = head; n != null; n = n.next) {
            result.add(n.value);
        }
        return result;
    }

    public Pair<T, MyList<T>> pick(int index) {
        MyList<T> rest = listFactory.create();
        T picked = null;
        int i = 0;
        for (Node<T> n = head; n != null; n = n.next, i++) {
            if (i == index) {
                picked = n.value;
            } else {
                rest.add(n.value);
            }
        }
        return new Pair<>(picked, rest);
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
