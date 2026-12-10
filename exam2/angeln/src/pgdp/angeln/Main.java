package pgdp.angeln;

import java.util.Arrays;

public class Main {
    public static int countIgloos(MapItem[][] map) {
        int count = 0;
        for (MapItem[] row : map) {
            for (MapItem item : row) {
                if (item == MapItem.IGLOO) {
                    count++;
                }
            }
        }
        return count;
    }

    public static boolean isValidSettlement(MapItem[][] map) {
        for (MapItem[] row : map) {
            if (row.length != map.length) {
                return false;
            }
        }
        return countIgloos(map) == map.length;
    }

    public static boolean isValidFishingHoleConstruction(MapItem[][] map) {
        int n = map.length;
        for (int i = 0; i < n; i++) {
            int inRow = 0;
            int inColumn = 0;
            for (int j = 0; j < n; j++) {
                inRow += map[i][j] == MapItem.FISHING_HOLE ? 1 : 0;
                inColumn += map[j][i] == MapItem.FISHING_HOLE ? 1 : 0;
            }
            if (inRow > 1 || inColumn > 1) {
                return false;
            }
        }
        return true;
    }

    public static Pair<Boolean, MapItem[][]> makeHoles(MapItem[][] map, int row, int column) {
        if (row == map.length) {
            return new Pair<>(true, map);
        }
        for (int c = column; c < map.length; c++) {
            if (map[row][c] != MapItem.EMPTY) {
                continue;
            }
            map[row][c] = MapItem.FISHING_HOLE;
            if (isValidFishingHoleConstruction(map) && makeHoles(map, row + 1, 0).getFirst()) {
                return new Pair<>(true, map);
            }
            map[row][c] = MapItem.EMPTY;
        }
        return new Pair<>(false, map);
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
