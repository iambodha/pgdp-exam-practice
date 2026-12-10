package pgdp.antarktis;

import java.util.Random;

/** Given helper. Do not change it. */
public final class PenguLib {
    private static Random random = new Random();
    static int calls;

    private PenguLib() {
    }

    /** Returns one of the two options at random. */
    public static String randomChoice(String option1, String option2) {
        calls++;
        return random.nextBoolean() ? option1 : option2;
    }

    static void setRandom(Random r) {
        random = r;
    }
}
