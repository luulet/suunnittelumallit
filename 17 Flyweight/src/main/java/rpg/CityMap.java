package rpg;

import java.util.Random;

public class CityMap extends Map {
    private static final Random RANDOM = new Random();

    public CityMap(int width, int height) {
        super(width, height);
    }

    @Override
    public Tile createTile() {
        return switch (RANDOM.nextInt(3)) {
            case 0 -> new RoadTile();
            case 1 -> new ForestTile();
            default -> new BuildingTile();
        };
    }
}
