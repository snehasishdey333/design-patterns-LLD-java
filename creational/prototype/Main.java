package creational.prototype;
// When to use:

// Creating a new object is costly or complex, and you can clone an existing one.

// You want to avoid creating from scratch.

// Example: Cloning a configuration object loaded from a database.

public class Main {
    public static void main(String[] args) {
        User originalUser = new User("Snehasish", "sd@mail.com", 25);
        // Clone the user
        User clonedUser = (User)originalUser.clone();
        System.out.println("Original: " + originalUser + originalUser.hashCode());
        System.out.println("Clone: " + clonedUser + clonedUser.hashCode());
    }
}
