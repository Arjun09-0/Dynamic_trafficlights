import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        TrafficController controller = new TrafficController();
        Scene scene = new Scene(controller.getUI(), 700, 600);

        primaryStage.setTitle("Smart Traffic Light Controller");
        primaryStage.setScene(scene);
        primaryStage.show();

        controller.startSimulation();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
