package rpg;

import java.util.Random;

public class WildernessMap extends Map {
    private static final Random RANDOM = new Random();

    public WildernessMap(int width, int height) {
        super(width, height);
    }

    @Override
    public Tile createTile() {
        return switch (RANDOM.nextInt(3)) {
            case 0 -> new SwampTile();
            case 1 -> new WaterTile();
            default -> new ForestTile();
        };
    }
}
