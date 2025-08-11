package creational.factory;

public class Main {
//     When to use:

// You want the subclass to decide which object to create.

// You want to avoid exposing the object creation logic to the client.

// Example: Creating different types of shapes (Circle, Square) without directly calling their constructors.
    public static void main(String[] args) {
        Shape s1=new ShapeFactory().getShape("Circle");
        Shape s2=new ShapeFactory().getShape("Rectangle");
        Shape s3=new ShapeFactory().getShape("Square");

        s1.draw();
        s2.draw();
        s3.draw();
    }
}
