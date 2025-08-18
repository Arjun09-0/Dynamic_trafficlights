import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.BorderPane;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Label;
import javafx.geometry.Pos;
import javafx.scene.control.Separator;
import javafx.scene.text.Font;
import javafx.scene.paint.Color;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.Region;

public class TrafficController {
    private TrafficLight north, south, east, west;
    private TrafficDashboard dashboard;
    private SimulationEngine engine;
    private Timeline timer;
    private ToggleGroup modeGroup;
    private RadioButton smartModeBtn, manualModeBtn;
    private Label statsLabel;
    private IntersectionView intersectionView;

    public TrafficController() {
        north = new TrafficLight();
        south = new TrafficLight();
        east  = new TrafficLight();
        west  = new TrafficLight();

        dashboard = new TrafficDashboard();
        engine = new SimulationEngine(north, south, east, west, dashboard);

        intersectionView = new IntersectionView(engine);

        modeGroup = new ToggleGroup();
        smartModeBtn = new RadioButton("Smart Mode");
        manualModeBtn = new RadioButton("Manual Mode");
        smartModeBtn.setToggleGroup(modeGroup);
        manualModeBtn.setToggleGroup(modeGroup);
        smartModeBtn.setSelected(true);

        statsLabel = new Label("Cars Passed: 0 | Avg Wait: 0s");
        statsLabel.setFont(Font.font("Arial", 18));
        statsLabel.setTextFill(Color.DARKBLUE);

        modeGroup.selectedToggleProperty().addListener((obs, old, selected) -> {
            if (selected == smartModeBtn) engine.setSmartMode(true);
            else engine.setSmartMode(false);
        });

        timer = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            engine.updateTrafficLights();
            statsLabel.setText("Cars Passed: " + engine.getCarsPassed() +
                               " | Avg Wait: " + engine.getAverageWaitTime() + "s");
            intersectionView.draw();
        }));
        timer.setCycleCount(Timeline.INDEFINITE);
    }

    public BorderPane getUI() {
        VBox controls = new VBox(10,
            dashboard.getGrid(),
            new Separator(),
            new HBox(20, smartModeBtn, manualModeBtn),
            new Separator(),
            statsLabel
        );
        controls.setAlignment(Pos.CENTER);
        controls.setStyle("-fx-background-color: #f4f4f4; -fx-padding: 20; -fx-border-radius: 10; -fx-background-radius: 10;");

        StackPane intersectionPane = new StackPane(intersectionView);
        intersectionPane.setPrefSize(420, 420);
        intersectionPane.setStyle("-fx-background-color: #e0e0e0; -fx-padding: 10; -fx-border-radius: 10; -fx-background-radius: 10;");
        intersectionPane.setEffect(new DropShadow(10, Color.GRAY));

        BorderPane root = new BorderPane();
        root.setLeft(controls);
        root.setCenter(intersectionPane);
        root.setStyle("-fx-background-color: #eaf6fb;");

        return root;
    }

    public void startSimulation() {
        engine.startVehicleSpawners();
        timer.play();
    }
}