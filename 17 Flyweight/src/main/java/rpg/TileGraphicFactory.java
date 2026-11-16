package rpg;

import javafx.scene.SnapshotParameters;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

import java.util.HashMap;

public class TileGraphicFactory {

    public static final int TILE_SIZE = 48;
    private static final java.util.Map<String, Image> CACHE = new HashMap<>();

    private TileGraphicFactory() {}

    public static Image getGraphic(String type) {
        return CACHE.computeIfAbsent(type, TileGraphicFactory::create);
    }

    public static int getCreatedCount() {
        return CACHE.size();
    }

    private static Image create(String type) {
        System.out.println("Creating graphic for: " + type);
        Canvas c = new Canvas(TILE_SIZE, TILE_SIZE);
        GraphicsContext g = c.getGraphicsContext2D();
        int s = TILE_SIZE;
        switch (type) {
            case "road" -> {
                g.setFill(Color.BURLYWOOD); g.fillRect(0, 0, s, s);
                g.setFill(Color.SADDLEBROWN); g.fillOval(10, 12, 8, 6); g.fillOval(28, 30, 8, 6);
            }
            case "forest" -> {
                g.setFill(Color.FORESTGREEN); g.fillRect(0, 0, s, s);
                g.setFill(Color.SADDLEBROWN); g.fillRect(21, 28, 6, 14);
                g.setFill(Color.DARKGREEN); g.fillPolygon(new double[]{24, 8, 40}, new double[]{4, 32, 32}, 3);
            }
            case "building" -> {
                g.setFill(Color.LIGHTGRAY); g.fillRect(0, 0, s, s);
                g.setFill(Color.SIENNA); g.fillRect(8, 20, 32, 22);
                g.setFill(Color.DARKRED); g.fillPolygon(new double[]{4, 24, 44}, new double[]{22, 6, 22}, 3);
                g.setFill(Color.BLACK); g.fillRect(21, 30, 8, 12);
            }
            case "swamp" -> {
                g.setFill(Color.DARKOLIVEGREEN); g.fillRect(0, 0, s, s);
                g.setFill(Color.DARKSLATEGRAY); g.fillOval(6, 8, 18, 12); g.fillOval(24, 26, 18, 12);
            }
            case "water" -> {
                g.setFill(Color.DODGERBLUE); g.fillRect(0, 0, s, s);
                g.setStroke(Color.WHITE); g.setLineWidth(2);
                g.strokeArc(6, 10, 16, 10, 0, 180, javafx.scene.shape.ArcType.OPEN);
                g.strokeArc(26, 28, 16, 10, 0, 180, javafx.scene.shape.ArcType.OPEN);
            }
            default -> { g.setFill(Color.MAGENTA); g.fillRect(0, 0, s, s); }
        }
        g.setStroke(Color.color(0, 0, 0, 0.3)); g.setLineWidth(1); g.strokeRect(0, 0, s, s);
        return c.snapshot(new SnapshotParameters(), null);
    }
}
