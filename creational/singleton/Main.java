public class Main {
//     When to use:

// You need exactly one instance of a class throughout the application.

// Example: Configuration manager, logging service, database connection pool.
    public static void main(String[] args) {
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        DatabaseConnection db2 = DatabaseConnection.getInstance();

        System.out.println(db1.hashCode());
        System.out.println(db2.hashCode());

        db1.query("SELECT * FROM orders");
    }
}
