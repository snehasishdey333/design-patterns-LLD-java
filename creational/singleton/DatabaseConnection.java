public class DatabaseConnection {
    public static DatabaseConnection dbConnection;
    private DatabaseConnection(){}
    public static DatabaseConnection getInstance() {
        if(dbConnection==null){
            synchronized (DatabaseConnection.class) {
                if(dbConnection==null){
                    dbConnection=new DatabaseConnection();
                }
            }
        }
        return dbConnection;
    }
    public void query(String sql) {
        System.out.println("Executing query: " + sql);
    }
}
