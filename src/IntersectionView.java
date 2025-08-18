import javafx.scene.layout.Pane;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class IntersectionView extends Pane {
    private Canvas canvas;
    private SimulationEngine engine;

    public IntersectionView(SimulationEngine engine) {
        this.engine = engine;
        canvas = new Canvas(400, 400);
        getChildren().add(canvas);
        draw();
    }

    public void draw() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, 400, 400);

        // Draw roads
        gc.setFill(Color.GRAY);
        gc.fillRect(150, 0, 100, 400); // vertical
        gc.fillRect(0, 150, 400, 100); // horizontal

        // Draw traffic lights (example positions)
        gc.setFill(getLightColor(engine.getNorthLight().getState()));
        gc.fillOval(190, 20, 20, 20);
        gc.setFill(getLightColor(engine.getSouthLight().getState()));
        gc.fillOval(190, 360, 20, 20);
        gc.setFill(getLightColor(engine.getEastLight().getState()));
        gc.fillOval(360, 190, 20, 20);
        gc.setFill(getLightColor(engine.getWestLight().getState()));
        gc.fillOval(20, 190, 20, 20);

        // Draw vehicle counts
        gc.setFill(Color.BLACK);
        gc.setFont(new Font(18));
    gc.fillText("N: " + engine.getDashboard().getVehicleCount("North"), 200, 60);
    gc.fillText("S: " + engine.getDashboard().getVehicleCount("South"), 200, 340);
    gc.fillText("E: " + engine.getDashboard().getVehicleCount("East"), 320, 200);
    gc.fillText("W: " + engine.getDashboard().getVehicleCount("West"), 60, 200);
    }

    private Color getLightColor(TrafficLight.State state) {
        switch (state) {
            case GREEN: return Color.LIMEGREEN;
            case YELLOW: return Color.YELLOW;
            case RED: return Color.RED;
            default: return Color.GRAY;
        }
    }
}