package rpg;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public abstract class Map {

    private final int width;
    private final int height;
    private final Tile[][] tiles;

    public Map(int width, int height) {
        this.width = width;
        this.height = height;
        this.tiles = new Tile[height][width];
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                tiles[y][x] = createTile();
            }
        }
    }

    public abstract Tile createTile();

    public Canvas render() {
        int size = TileGraphicFactory.TILE_SIZE;
        Canvas canvas = new Canvas(width * size, height * size);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Image img = TileGraphicFactory.getGraphic(tiles[y][x].getType());
                gc.drawImage(img, x * size, y * size);
            }
        }
        return canvas;
    }
}
