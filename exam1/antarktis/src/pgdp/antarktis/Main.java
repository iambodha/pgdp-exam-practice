package pgdp.antarktis;

/** Not graded. Use it to try your classes by hand. */
public class Main {
    public static void main(String[] args) {
        Penguin mum = new Penguin();
        mum.setFavouriteFish("Hering");
        Penguin dad = new Penguin();
        dad.setFavouriteFish("Lachs");

        Penguin chick = mum.mate(dad).hatch();
        System.out.println(chick.getFavouriteFish() + " " + mum.isParentOf(chick) + " " + chick.isChildOf(dad));
    }
}
