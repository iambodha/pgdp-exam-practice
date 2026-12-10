package pgdp.antarktis;

public class Egg {
    private final Penguin parent1;
    private final Penguin parent2;

    Egg(Penguin parent1, Penguin parent2) {
        this.parent1 = parent1;
        this.parent2 = parent2;
    }

    public Penguin hatch() {
        String fish = PenguLib.randomChoice(parent1.getFavouriteFish(), parent2.getFavouriteFish());
        return new Penguin(parent1, parent2, fish);
    }
}
