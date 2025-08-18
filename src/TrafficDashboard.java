import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.GridPane;
import javafx.scene.shape.Circle;
import javafx.scene.paint.Color;

public class TrafficDashboard {
    private Slider northSlider, southSlider, eastSlider, westSlider;
    private Circle northCircle, southCircle, eastCircle, westCircle;
    private GridPane grid;

    public TrafficDashboard() {
        grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        northSlider = createSlider();
        southSlider = createSlider();
        eastSlider  = createSlider();
        westSlider  = createSlider();

        northCircle = createLightCircle();
        southCircle = createLightCircle();
        eastCircle  = createLightCircle();
        westCircle  = createLightCircle();

        grid.addRow(0, new Label("North Vehicles:"), northSlider, northCircle);
        grid.addRow(1, new Label("South Vehicles:"), southSlider, southCircle);
        grid.addRow(2, new Label("East Vehicles:"),  eastSlider,  eastCircle);
        grid.addRow(3, new Label("West Vehicles:"),  westSlider,  westCircle);
    }

    private Slider createSlider() {
        Slider slider = new Slider(0, 50, 0);
        slider.setShowTickLabels(true);
        slider.setShowTickMarks(true);
        slider.setMajorTickUnit(10);
        return slider;
    }

    private Circle createLightCircle() {
        Circle circle = new Circle(15);
        circle.setStroke(Color.BLACK);
        circle.setFill(Color.GRAY);
        return circle;
    }

    public GridPane getGrid() { return grid; }

    public int getVehicleCount(String direction) {
        switch (direction) {
            case "North": return (int) northSlider.getValue();
            case "South": return (int) southSlider.getValue();
            case "East":  return (int) eastSlider.getValue();
            case "West":  return (int) westSlider.getValue();
        }
        return 0;
    }

    public void setVehicleCount(String direction, int value) {
        switch (direction) {
            case "North": northSlider.setValue(Math.max(0, value)); break;
            case "South": southSlider.setValue(Math.max(0, value)); break;
            case "East":  eastSlider.setValue(Math.max(0, value)); break;
            case "West":  westSlider.setValue(Math.max(0, value)); break;
        }
    }

    public void setLightState(String direction, TrafficLight.State state) {
        Color color;
        switch (state) {
            case GREEN: color = Color.LIMEGREEN; break;
            case YELLOW: color = Color.YELLOW; break;
            case RED: color = Color.RED; break;
            default: color = Color.GRAY;
        }
        switch (direction) {
            case "North": northCircle.setFill(color); break;
            case "South": southCircle.setFill(color); break;
            case "East":  eastCircle.setFill(color); break;
            case "West":  westCircle.setFill(color); break;
        }
    }
}
