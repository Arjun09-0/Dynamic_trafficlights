public class SimulationEngine {
    public TrafficLight getNorthLight() { return northLight; }
    public TrafficLight getSouthLight() { return southLight; }
    public TrafficLight getEastLight() { return eastLight; }
    public TrafficLight getWestLight() { return westLight; }
    public TrafficDashboard getDashboard() { return dashboard; }
    private TrafficLight northLight, southLight, eastLight, westLight;
    private TrafficDashboard dashboard;
    private boolean smartMode = true;
    private int greenTimer = 0;
    private int currentGreenIdx = -1;
    private int carsPassed = 0;
    private int totalWaitTime = 0;
    private int totalCars = 0;

    private Thread northSpawner, southSpawner, eastSpawner, westSpawner;
    private volatile boolean running = false;

    public SimulationEngine(TrafficLight n, TrafficLight s, TrafficLight e, TrafficLight w, TrafficDashboard dash) {
        this.northLight = n;
        this.southLight = s;
        this.eastLight = e;
        this.westLight = w;
        this.dashboard = dash;
    }

    public void setSmartMode(boolean smart) { smartMode = smart; }

    public void startVehicleSpawners() {
        running = true;
        northSpawner = new Thread(() -> spawnVehicles("North"));
        southSpawner = new Thread(() -> spawnVehicles("South"));
        eastSpawner  = new Thread(() -> spawnVehicles("East"));
        westSpawner  = new Thread(() -> spawnVehicles("West"));
        northSpawner.setDaemon(true);
        southSpawner.setDaemon(true);
        eastSpawner.setDaemon(true);
        westSpawner.setDaemon(true);
        northSpawner.start();
        southSpawner.start();
        eastSpawner.start();
        westSpawner.start();
    }

    private void spawnVehicles(String direction) {
        while (running) {
            try { Thread.sleep(1500 + (int)(Math.random() * 2000)); } catch (InterruptedException e) { break; }
            int current = dashboard.getVehicleCount(direction);
            dashboard.setVehicleCount(direction, current + 1);
            totalCars++;
        }
    }

    public void updateTrafficLights() {
        int northCount = dashboard.getVehicleCount("North");
        int southCount = dashboard.getVehicleCount("South");
        int eastCount  = dashboard.getVehicleCount("East");
        int westCount  = dashboard.getVehicleCount("West");

        int[] counts = {northCount, southCount, eastCount, westCount};
        String[] dirs = {"North", "South", "East", "West"};
        TrafficLight[] lights = {northLight, southLight, eastLight, westLight};

        // Calculate green times
        int total = northCount + southCount + eastCount + westCount;
        if (total == 0) total = 1;
        int[] times = new int[4];
        for (int i = 0; i < 4; i++)
            times[i] = smartMode ? (5 + counts[i] * 20 / total) : 10;

        for (int i = 0; i < 4; i++)
            lights[i].setGreenTime(times[i]);

        // Pick next direction if needed
        if (currentGreenIdx == -1 || greenTimer <= 0 || counts[currentGreenIdx] == 0) {
            int nextIdx = 0;
            if (smartMode) {
                int max = 0;
                for (int i = 0; i < 4; i++)
                    if (counts[i] > max) { max = counts[i]; nextIdx = i; }
            } else {
                nextIdx = (currentGreenIdx + 1) % 4;
            }
            currentGreenIdx = nextIdx;
            greenTimer = times[nextIdx];
        }

        // Set lights
        for (int i = 0; i < 4; i++) {
            if (i == currentGreenIdx && counts[i] > 0)
                lights[i].setState(TrafficLight.State.GREEN);
            else
                lights[i].setState(TrafficLight.State.RED);
            dashboard.setLightState(dirs[i], lights[i].getState());
        }

        // Move car in green direction
        if (currentGreenIdx != -1 && counts[currentGreenIdx] > 0) {
            dashboard.setVehicleCount(dirs[currentGreenIdx], counts[currentGreenIdx] - 1);
            carsPassed++;
            totalWaitTime += total / 4; // crude average wait
        }

        if (greenTimer > 0) greenTimer--;
    }

    public int getCarsPassed() { return carsPassed; }
    public int getAverageWaitTime() { return carsPassed == 0 ? 0 : totalWaitTime / carsPassed; }
}
