public class TrafficLight {
    public enum State { RED, GREEN, YELLOW }
    private State state;
    private int greenTime;

    public TrafficLight() {
        state = State.RED;
        greenTime = 5;
    }

    public State getState() { return state; }
    public void setState(State state) { this.state = state; }
    public int getGreenTime() { return greenTime; }
    public void setGreenTime(int time) { this.greenTime = time; }
}
