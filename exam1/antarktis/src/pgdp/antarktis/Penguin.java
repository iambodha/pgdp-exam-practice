package pgdp.antarktis;

public class Penguin {
    private static final Huddle HUDDLE = new Huddle();
    private static int nextId;

    private int id;
    private String favouriteFish;
    private final Penguin parent1;
    private final Penguin parent2;

    public Penguin() {
        this(null, null, null);
    }

    Penguin(Penguin parent1, Penguin parent2, String favouriteFish) {
        this.id = nextId++;
        this.parent1 = parent1;
        this.parent2 = parent2;
        this.favouriteFish = favouriteFish;
    }

    // Do not change this method.
    public int getId() {
        return id;
    }

    public String getFavouriteFish() {
        return favouriteFish;
    }

    public void setFavouriteFish(String favouriteFish) {
        this.favouriteFish = favouriteFish;
    }

    public Egg mate(Penguin other) {
        return new Egg(this, other);
    }

    public boolean isParentOf(Penguin child) {
        return child.parent1 == this || child.parent2 == this;
    }

    public boolean isChildOf(Penguin parent) {
        return parent.isParentOf(this);
    }

    public boolean isSiblingOf(Penguin sibling) {
        if (sibling == this) {
            return false;
        }
        return (parent1 != null && parent1.isParentOf(sibling)) || (parent2 != null && parent2.isParentOf(sibling));
    }

    public boolean isGrandParentOf(Penguin grandChild) {
        return (grandChild.parent1 != null && isParentOf(grandChild.parent1))
                || (grandChild.parent2 != null && isParentOf(grandChild.parent2));
    }

    public void joinHuddle() {
        HUDDLE.increment();
    }

    public void leaveHuddle() {
        HUDDLE.decrement();
    }

    public Huddle getHuddle() {
        return HUDDLE;
    }
}
