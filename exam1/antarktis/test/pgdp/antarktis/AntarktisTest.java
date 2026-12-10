package pgdp.antarktis;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Exam 1 · Task 2 · Leben in der Antarktis (15 P.)")
class AntarktisTest {
    private static Penguin penguin(String fish) {
        Penguin p = new Penguin();
        p.setFavouriteFish(fish);
        return p;
    }

    private static Penguin child(Penguin a, Penguin b) {
        return a.mate(b).hatch();
    }

    @Test
    @DisplayName("Lieblingsfisch: getter and setter (1 P.)")
    void favouriteFish() {
        Penguin p = new Penguin();
        p.setFavouriteFish("Hering");
        assertEquals("Hering", p.getFavouriteFish());
        p.setFavouriteFish("Lachs");
        assertEquals("Lachs", p.getFavouriteFish());
    }

    @Test
    @DisplayName("IDs are unique, also for hatched penguins (2 P.)")
    void uniqueIds() {
        Set<Integer> ids = new HashSet<>();
        Penguin a = penguin("Hering");
        Penguin b = penguin("Lachs");
        assertTrue(ids.add(a.getId()));
        assertTrue(ids.add(b.getId()));
        for (int i = 0; i < 20; i++) {
            assertTrue(ids.add(new Penguin().getId()), "duplicate id");
            assertTrue(ids.add(child(a, b).getId()), "duplicate id for a hatched penguin");
        }
    }

    @Test
    @DisplayName("Pingu-Ei: hatch uses PenguLib.randomChoice on the parents' fish (3 P.)")
    void hatch() {
        Penguin mum = penguin("Hering");
        Penguin dad = penguin("Lachs");
        PenguLib.setRandom(new Random(42));
        Set<String> seen = new HashSet<>();
        for (int i = 0; i < 40; i++) {
            int before = PenguLib.calls;
            Egg egg = mum.mate(dad);
            assertNotNull(egg, "mate must return an egg");
            Penguin chick = egg.hatch();
            assertNotNull(chick, "hatch must return a penguin");
            assertEquals(before + 1, PenguLib.calls, "hatch must call PenguLib.randomChoice exactly once");
            assertTrue(Set.of("Hering", "Lachs").contains(chick.getFavouriteFish()));
            seen.add(chick.getFavouriteFish());
        }
        assertEquals(Set.of("Hering", "Lachs"), seen, "both parents' fish must be possible");
    }

    @Test
    @DisplayName("Eltern: isParentOf (2 P.)")
    void parent() {
        Penguin mum = penguin("Hering");
        Penguin dad = penguin("Lachs");
        Penguin other = penguin("Thunfisch");
        Penguin chick = child(mum, dad);
        assertTrue(mum.isParentOf(chick));
        assertTrue(dad.isParentOf(chick));
        assertFalse(other.isParentOf(chick));
        assertFalse(chick.isParentOf(mum));
        assertFalse(mum.isParentOf(dad));
        assertFalse(mum.isParentOf(mum));
    }

    @Test
    @DisplayName("Kinder: isChildOf (1 P.)")
    void childOf() {
        Penguin mum = penguin("Hering");
        Penguin dad = penguin("Lachs");
        Penguin chick = child(mum, dad);
        assertTrue(chick.isChildOf(mum));
        assertTrue(chick.isChildOf(dad));
        assertFalse(mum.isChildOf(chick));
        assertFalse(chick.isChildOf(penguin("Kabeljau")));
    }

    @Test
    @DisplayName("Geschwister: isSiblingOf (2 P.)")
    void sibling() {
        Penguin mum = penguin("Hering");
        Penguin dad = penguin("Lachs");
        Penguin stranger = penguin("Thunfisch");
        Penguin a = child(mum, dad);
        Penguin b = child(mum, dad);
        Penguin half = child(mum, stranger);
        Penguin unrelated = child(stranger, penguin("Makrele"));
        assertTrue(a.isSiblingOf(b));
        assertTrue(b.isSiblingOf(a));
        assertTrue(a.isSiblingOf(half), "one common parent is enough");
        assertFalse(a.isSiblingOf(a), "nobody is their own sibling");
        assertFalse(a.isSiblingOf(unrelated));
        assertFalse(mum.isSiblingOf(dad), "penguins without known parents are not siblings");
    }

    @Test
    @DisplayName("Großeltern: isGrandParentOf (2 P.)")
    void grandParent() {
        Penguin granny = penguin("Hering");
        Penguin grandpa = penguin("Lachs");
        Penguin mum = child(granny, grandpa);
        Penguin dad = penguin("Thunfisch");
        Penguin chick = child(mum, dad);
        assertTrue(granny.isGrandParentOf(chick));
        assertTrue(grandpa.isGrandParentOf(chick));
        assertFalse(dad.isGrandParentOf(chick));
        assertFalse(mum.isGrandParentOf(chick));
        assertFalse(chick.isGrandParentOf(granny));
        assertFalse(granny.isGrandParentOf(mum));
    }

    @Test
    @DisplayName("Huddle: one huddle for all, join and leave (2 P.)")
    void huddle() {
        Penguin a = new Penguin();
        Penguin b = new Penguin();
        Huddle huddle = a.getHuddle();
        assertNotNull(huddle);
        assertSame(huddle, b.getHuddle(), "all penguins share one huddle");
        int before = huddle.getSize();
        a.joinHuddle();
        b.joinHuddle();
        assertEquals(before + 2, huddle.getSize());
        a.leaveHuddle();
        assertEquals(before + 1, huddle.getSize());
        Penguin late = new Penguin();
        assertSame(huddle, late.getHuddle());
        b.leaveHuddle();
        assertEquals(before, late.getHuddle().getSize());
    }
}
