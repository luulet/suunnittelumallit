package pixelart;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.HashMap;
import java.util.Map;

/** Invoker + GUI. */
public class Main extends Application {
    private static final int CELL = 50;

    private final PixelGrid grid = new PixelGrid();
    private final Map<KeyCode, Command> keyBindings = new HashMap<>();

    @Override
    public void start(Stage stage) {
        keyBindings.put(KeyCode.UP, new MoveCursorUpCommand(grid));
        keyBindings.put(KeyCode.DOWN, new MoveCursorDownCommand(grid));
        keyBindings.put(KeyCode.LEFT, new MoveCursorLeftCommand(grid));
        keyBindings.put(KeyCode.RIGHT, new MoveCursorRightCommand(grid));
        keyBindings.put(KeyCode.SPACE, new TogglePixelCommand(grid));
        Command generate = new GenerateCodeCommand(grid);

        Canvas canvas = new Canvas(PixelGrid.SIZE * CELL, PixelGrid.SIZE * CELL);
        Button button = new Button("Create Code");
        button.setFocusTraversable(false); // keep arrows/space for the grid
        button.setOnAction(e -> generate.execute());

        VBox root = new VBox(10, canvas, button);
        root.setStyle("-fx-padding: 10; -fx-alignment: center;");
        Scene scene = new Scene(root);

        scene.addEventFilter(javafx.scene.input.KeyEvent.KEY_PRESSED, e -> {
            Command c = keyBindings.get(e.getCode());
            if (c != null) {
                c.execute();
                draw(canvas.getGraphicsContext2D());
                e.consume();
            }
        });

        draw(canvas.getGraphicsContext2D());
        stage.setTitle("Pixel Art Editor");
        stage.setScene(scene);
        stage.show();
    }

    private void draw(GraphicsContext g) {
        g.setFill(Color.WHITE);
        g.fillRect(0, 0, PixelGrid.SIZE * CELL, PixelGrid.SIZE * CELL);
        for (int r = 0; r < PixelGrid.SIZE; r++) {
            for (int c = 0; c < PixelGrid.SIZE; c++) {
                if (grid.isOn(r, c)) {
                    g.setFill(Color.DARKBLUE);
                    g.fillRect(c * CELL, r * CELL, CELL, CELL);
                }
                g.setStroke(Color.LIGHTGRAY);
                g.strokeRect(c * CELL, r * CELL, CELL, CELL);
            }
        }
        g.setStroke(Color.RED);
        g.setLineWidth(3);
        g.strokeRect(grid.getCursorCol() * CELL + 2, grid.getCursorRow() * CELL + 2, CELL - 4, CELL - 4);
        g.setLineWidth(1);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
