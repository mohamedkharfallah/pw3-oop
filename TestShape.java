package tuto;

public class TestShape {

    public static void main(String[] args) {

        Rectangle r = new Rectangle(5,4);
        Circle c = new Circle(3);

        System.out.println(r.area());
        System.out.println(r.perimeter());

        System.out.println(c.area());
        System.out.println(c.perimeter());
    }
}