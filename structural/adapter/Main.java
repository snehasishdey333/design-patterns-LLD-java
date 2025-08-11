package structural.adapter;
// When to use Adapter pattern:
// You have an existing class (the Adaptee) whose interface doesn’t match what your client expects.

// You want to reuse that existing class but your client code expects a different interface (the Target).

// You need to integrate third-party or legacy code into your system without modifying it.

// You want to provide a wrapper that converts calls from the client into calls the adaptee understands.

// Real-life Story
// You have a Laptop that charges using a USB-C port.

// You have an Old Charger that uses a round pin connector.

// An Adapter converts the old charger’s round pin into USB-C so it works with the laptop.
public class Main {
    public static void main(String[] args) {
        // Old charger (incompatible)
        RoundPinCharger oldCharger = new RoundPinCharger();

        // Use adapter to make it compatible
        TypeCCharger adapter = new Adapter(oldCharger);

        // Laptop now charges using old charger via adapter
        Laptop myLaptop = new Laptop(adapter);
        myLaptop.chargeLaptop();
    }
}
