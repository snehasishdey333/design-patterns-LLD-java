package creational.builder;

public class Main {
//     When to use:

// An object has many optional parameters or complex construction.

// You want step-by-step object creation without a telescoping constructor.

// Example: UserBuilder for building User objects with optional age, address, etc.
    public static void main(String[] args) {
        User user=new User.UserBuilder("Snehasish","Dey","sd@mail.com").setAddress("Kolkata").setAge(25).build();
        System.err.println(user);
    }
}
