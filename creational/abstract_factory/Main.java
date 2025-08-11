package creational.abstract_factory;

public class Main {
//     When to use:

// You need to create families of related objects without specifying their concrete classes.

// Example: UI toolkit with DarkThemeFactory and LightThemeFactory that both produce buttons, checkboxes, etc., consistent with the theme.
    public static void main(String[] args) {
        ShapeFactory s1=new ShapeFactoryImpl();
        s1.createCircle().draw();
        s1.createRectangle().draw();
        s1.createSquare().draw();
    }
}
