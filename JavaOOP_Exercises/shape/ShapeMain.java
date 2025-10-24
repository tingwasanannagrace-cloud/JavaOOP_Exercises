package shape;

public class ShapeMain {
     public static void main(String[] args) {
        Shape r = new Rectangle(4, 5);
        Shape c = new Circle(3);
        Shape t = new Triangle(3, 4, 5);

        System.out.println("Rectangle area: " + r.calculateArea());
        System.out.println("Circle area: " + c.calculateArea());
        System.out.println("Triangle area: " + t.calculateArea());
    }
}
    

