package trafficlight;

public class TrafficLightMain {
     public static void main(String[] args) {
        TrafficLight light = new TrafficLight("Red", 30);
        System.out.println(light);
        System.out.println("Is red? " + light.isRed());

        light.changeColor("Green", 45);
        System.out.println(light);
        System.out.println("Is green? " + light.isGreen());
    }
}
    

