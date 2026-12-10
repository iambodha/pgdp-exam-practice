package pgdp.angeln;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static pgdp.angeln.MapItem.EMPTY;
import static pgdp.angeln.MapItem.FISHING_HOLE;
import static pgdp.angeln.MapItem.IGLOO;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(5)
@DisplayName("Exam 2 · Task 3 · Angeln (10 P.)")
class AngelnTest {
    private static MapItem[][] copy(MapItem[][] map) {
        MapItem[][] c = new MapItem[map.length][];
        for (int i = 0; i < map.length; i++) {
            c[i] = map[i].clone();
        }
        return c;
    }

    @Test
    @DisplayName("1 countIgloos, also on non-rectangular maps (2 P.)")
    void countIgloos() {
        assertEquals(0, Main.countIgloos(new MapItem[][] {{EMPTY, EMPTY}, {EMPTY, EMPTY}, {EMPTY, EMPTY}}));
        assertEquals(2, Main.countIgloos(new MapItem[][] {{EMPTY, EMPTY}, {IGLOO, EMPTY}, {EMPTY, IGLOO}}));
        assertEquals(5, Main.countIgloos(new MapItem[][] {{IGLOO, IGLOO}, {IGLOO, EMPTY, IGLOO}, {FISHING_HOLE, IGLOO}}));
        assertEquals(0, Main.countIgloos(new MapItem[][] {}));
    }

    @Test
    @DisplayName("2 isValidSettlement on rectangular maps (1 P.)")
    void settlementRectangular() {
        assertTrue(Main.isValidSettlement(new MapItem[][] {{EMPTY, IGLOO}, {IGLOO, EMPTY}}));
        assertTrue(Main.isValidSettlement(new MapItem[][] {{EMPTY, IGLOO, EMPTY}, {EMPTY, EMPTY, EMPTY}, {EMPTY, IGLOO, IGLOO}}));
        assertFalse(Main.isValidSettlement(new MapItem[][] {{EMPTY, IGLOO, EMPTY}, {EMPTY, EMPTY, EMPTY}, {IGLOO, IGLOO, IGLOO}}));
        assertFalse(Main.isValidSettlement(new MapItem[][] {{IGLOO, IGLOO, IGLOO}, {EMPTY, EMPTY, EMPTY}}));
        assertFalse(Main.isValidSettlement(new MapItem[][] {{IGLOO, EMPTY}, {IGLOO, EMPTY}, {IGLOO, EMPTY}}));
    }

    @Test
    @DisplayName("2 isValidSettlement on non-rectangular maps (1 P.)")
    void settlementJagged() {
        assertFalse(Main.isValidSettlement(new MapItem[][] {{IGLOO, EMPTY}, {IGLOO}}));
        assertFalse(Main.isValidSettlement(new MapItem[][] {{IGLOO, IGLOO}, {EMPTY}}));
        assertFalse(Main.isValidSettlement(new MapItem[][] {{EMPTY}, {IGLOO, IGLOO}}));
    }

    @Test
    @DisplayName("3 isValidFishingHoleConstruction (2 P.)")
    void fishingHoles() {
        assertTrue(Main.isValidFishingHoleConstruction(new MapItem[][] {{IGLOO, FISHING_HOLE}, {FISHING_HOLE, IGLOO}}));
        assertTrue(Main.isValidFishingHoleConstruction(
                new MapItem[][] {{IGLOO, FISHING_HOLE, EMPTY}, {EMPTY, IGLOO, EMPTY}, {IGLOO, EMPTY, FISHING_HOLE}}));
        assertFalse(Main.isValidFishingHoleConstruction(
                new MapItem[][] {{IGLOO, FISHING_HOLE, EMPTY}, {EMPTY, IGLOO, EMPTY}, {IGLOO, FISHING_HOLE, FISHING_HOLE}}));
        assertFalse(Main.isValidFishingHoleConstruction(
                new MapItem[][] {{IGLOO, FISHING_HOLE, EMPTY}, {IGLOO, EMPTY, IGLOO}, {FISHING_HOLE, FISHING_HOLE, FISHING_HOLE}}));
        assertTrue(Main.isValidFishingHoleConstruction(new MapItem[][] {{IGLOO, EMPTY}, {EMPTY, IGLOO}}));
    }

    private static void assertSolved(MapItem[][] input) {
        MapItem[][] original = copy(input);
        Pair<Boolean, MapItem[][]> result = Main.makeHoles(input, 0, 0);
        assertNotNull(result);
        assertTrue(result.getFirst(), "Expected a solution, but none was found");
        MapItem[][] map = result.getSecond();
        int n = original.length;
        assertEquals(n, map.length);
        for (int r = 0; r < n; r++) {
            int holesInRow = 0;
            int holesInColumn = 0;
            for (int c = 0; c < n; c++) {
                if (original[r][c] == IGLOO) {
                    assertEquals(IGLOO, map[r][c], "igloos must stay where they are");
                }
                holesInRow += map[r][c] == FISHING_HOLE ? 1 : 0;
                holesInColumn += map[c][r] == FISHING_HOLE ? 1 : 0;
            }
            assertEquals(1, holesInRow, "row " + r + " needs exactly one fishing hole");
            assertEquals(1, holesInColumn, "column " + r + " needs exactly one fishing hole");
        }
    }

    @Test
    @DisplayName("4 makeHoles finds a placement (3 P.)")
    void makeHolesSolvable() {
        assertSolved(new MapItem[][] {{IGLOO, EMPTY}, {EMPTY, IGLOO}});
        assertSolved(new MapItem[][] {{EMPTY, EMPTY, EMPTY}, {IGLOO, EMPTY, EMPTY}, {EMPTY, IGLOO, IGLOO}});
        assertSolved(new MapItem[][] {
            {EMPTY, EMPTY, EMPTY, EMPTY}, {EMPTY, EMPTY, IGLOO, EMPTY}, {IGLOO, EMPTY, IGLOO, EMPTY}, {IGLOO, EMPTY, EMPTY, EMPTY}});
        assertSolved(new MapItem[][] {
            {IGLOO, IGLOO, EMPTY, EMPTY, EMPTY}, {EMPTY, IGLOO, EMPTY, EMPTY, EMPTY}, {EMPTY, EMPTY, EMPTY, IGLOO, EMPTY},
            {EMPTY, EMPTY, EMPTY, EMPTY, EMPTY}, {EMPTY, EMPTY, IGLOO, EMPTY, EMPTY}});
    }

    @Test
    @DisplayName("4 makeHoles reports impossible maps (1 P.)")
    void makeHolesUnsolvable() {
        assertFalse(Main.makeHoles(new MapItem[][] {{EMPTY, EMPTY, EMPTY}, {EMPTY, EMPTY, EMPTY}, {IGLOO, IGLOO, IGLOO}}, 0, 0).getFirst());
        assertFalse(Main.makeHoles(new MapItem[][] {{EMPTY, EMPTY, EMPTY}, {IGLOO, IGLOO, IGLOO}, {EMPTY, EMPTY, EMPTY}}, 0, 0).getFirst());
        assertFalse(Main.makeHoles(new MapItem[][] {{EMPTY, EMPTY, IGLOO}, {EMPTY, EMPTY, IGLOO}, {EMPTY, EMPTY, IGLOO}}, 0, 0).getFirst());
    }
}
