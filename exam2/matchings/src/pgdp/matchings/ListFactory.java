package pgdp.matchings;

/** Given. Inside the methods you implement, create every new list with MyList.listFactory.create(). */
public class ListFactory {
    public <T> MyList<T> create() {
        return new MyList<>();
    }
}
