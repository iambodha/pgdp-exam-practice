package pgdp.angeln;

import java.util.Arrays;

public class Main {
    public static int countIgloos(MapItem[][] map) {
        throw new UnsupportedOperationException("TODO: countIgloos");
    }

    public static boolean isValidSettlement(MapItem[][] map) {
        throw new UnsupportedOperationException("TODO: isValidSettlement");
    }

    public static boolean isValidFishingHoleConstruction(MapItem[][] map) {
        throw new UnsupportedOperationException("TODO: isValidFishingHoleConstruction");
    }

    public static Pair<Boolean, MapItem[][]> makeHoles(MapItem[][] map, int row, int column) {
        throw new UnsupportedOperationException("TODO: makeHoles");
    }

    /** Not graded. Use it to try your methods by hand. */
    public static void main(String[] args) {
        MapItem e = MapItem.EMPTY;
        MapItem i = MapItem.IGLOO;
        MapItem[][] map = {{e, e, e}, {i, e, e}, {e, i, i}};
        System.out.println(countIgloos(map) + " " + isValidSettlement(map));
        Pair<Boolean, MapItem[][]> result = makeHoles(map, 0, 0);
        System.out.println(result.getFirst());
        for (MapItem[] row : result.getSecond()) {
            System.out.println(Arrays.toString(row));
        }
    }
}
