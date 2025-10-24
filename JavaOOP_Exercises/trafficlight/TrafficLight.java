package trafficlight;

public class TrafficLight {
    private String color;
    private int duration; // 

    public TrafficLight(String color, int duration) {
        this.color = color;
        this.duration = duration;
    }

    public void changeColor(String newColor, int newDuration) {
        this.color = newColor;
        this.duration = newDuration;
    }

    public boolean isRed() {
        return "Red".equalsIgnoreCase(color);
    }

    public boolean isGreen() {
        return "Green".equalsIgnoreCase(color);
    }

    @Override
    public String toString() {
        return "Color: " + color + ", Duration: " + duration + " seconds";
    }
}

    

