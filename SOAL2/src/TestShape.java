

public class TestShape {
    public static void main(String[] args) {
        
        Shape s1 = new Shape();
        System.out.println(s1);

        Circle c1 = new Circle(2.5, "blue", true);
        System.out.println(c1);
        System.out.println("Area: " + c1.getArea());
        System.out.println("Perimeter: " + c1.getPerimeter());

        Rectangle r1 = new Rectangle(3, 4, "yellow", false);
        System.out.println(r1);
        System.out.println("Area: " + r1.getArea());
        System.out.println("Perimeter: " + r1.getPerimeter());

        Square sq1 = new Square(5, "red", true);
        System.out.println("sq1");
        System.out.println("Area: " + sq1.getArea());
        System.out.println("Perimeter: " + sq1.getPerimeter());

    }
}
