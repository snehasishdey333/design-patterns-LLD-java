package creational.prototype;
class User implements Prototype {
    private String name;
    private String email;
    private int age;

    public User(String name, String email, int age) {
        this.name = name;
        this.email = email;
        this.age = age;
    }

    // Copy constructor
    public User(User user) {
        this.name = user.name;
        this.email = user.email;
        this.age = user.age;
    }

    @Override
    public Prototype clone() {
        return new User(this); // uses copy constructor
    }

    @Override
    public String toString() {
        return "User {name='" + name + "', email='" + email + "', age=" + age + "}";
    }
}
