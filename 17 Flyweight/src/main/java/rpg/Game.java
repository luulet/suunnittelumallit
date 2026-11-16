package rpg;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

/** JavaFX application: creates two maps via factory methods and renders them. */
public class Game extends Application {

    private static final int W = 12;
    private static final int H = 12;

    public Map createCityMap() { return new CityMap(W, H); }

    public Map createWildernessMap() { return new WildernessMap(W, H); }

    @Override
    public void start(Stage stage) {
        HBox root = new HBox(10, createCityMap().render(), createWildernessMap().render());
        stage.setTitle("RPG map (Flyweight graphics: " + TileGraphicFactory.getCreatedCount() + " shared images)");
        stage.setScene(new Scene(root));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
